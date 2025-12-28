package com.sampleprsctice.seekhopracticetaskapp.data.repository

import com.sampleprsctice.seekhopracticetaskapp.data.local.dao.AnimeDao
import com.sampleprsctice.seekhopracticetaskapp.data.remote.RetrofitInstance
import com.sampleprsctice.seekhopracticetaskapp.data.remote.dto.toAnime
import com.sampleprsctice.seekhopracticetaskapp.data.remote.dto.toAnimeDetail
import com.sampleprsctice.seekhopracticetaskapp.data.remote.dto.toAnimeEntity
import com.sampleprsctice.seekhopracticetaskapp.data.remote.dto.toBasicAnime
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Anime
import com.sampleprsctice.seekhopracticetaskapp.domain.model.AnimeDetail
import com.sampleprsctice.seekhopracticetaskapp.domain.model.ImageJpg
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Images
import com.sampleprsctice.seekhopracticetaskapp.presentation.common.utils.NetworkHelper
import com.sampleprsctice.seekhopracticetaskapp.presentation.common.utils.Resource
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.transform

class AnimeRepository @Inject constructor(
    private val animeDao: AnimeDao,
    private val networkHelper: NetworkHelper
) {

    private val apiService = RetrofitInstance.apiService

    fun getTopAnime(forceRefresh: Boolean = false): Flow<Resource<List<Anime>>> = flow {
        emit(Resource.Loading())

        try {
            val cachedList = animeDao.getAllAnime()
                .first()
                .map { it.toAnime() }
            // Return cached data if available and not forcing refresh
            if (cachedList.isNotEmpty() && !forceRefresh) {
                emit(Resource.Success(cachedList))
                return@flow
            }

            // Check network connectivity
            if (!networkHelper.isNetworkAvailable()) {
                if (cachedList.isNotEmpty()) {
                    emit(Resource.Success(cachedList, isFromCache = true))
                } else {
                    emit(Resource.Error("No internet connection", isFromCache = true))
                }
                return@flow
            }

            // Fetch from network
            val response = apiService.getTopAnime()

            if (response.isSuccessful) {
                val animeList = response.body()?.data?.map { it.toAnimeDetail().toBasicAnime() }
                    ?: emptyList<Anime>()

                // Save to database
                animeDao.deleteAllAnime()
                animeDao.insertAllAnime(animeList.map { it.toAnimeEntity() })

                emit(Resource.Success(animeList))
            } else {
                emit(Resource.Error("Failed to fetch anime: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Error: ${e.message ?: "Unknown error"}"))
        }
    }

    fun getAnimeById(malId: Int, forceRefresh: Boolean = false): Flow<Resource<AnimeDetail>> =
        flow {
            emit(Resource.Loading())

            try {
                // Check cache first
                val cachedAnime = animeDao.getAnimeById(malId)
                val cachedDetail = cachedAnime?.let {
                    // Create basic detail from cached anime
                    AnimeDetail(
                        malId = it.malId,
                        title = it.title,
                        titleEnglish = it.titleEnglish,
                        titleJapanese = it.titleJapanese,
                        episodes = it.episodes,
                        score = it.score,
                        scoredBy = null, // Not in cached entity
                        synopsis = it.synopsis,
                        background = null, // Not in cached entity
                        rating = null, // Not in cached entity
                        duration = null, // Not in cached entity
                        status = null, // Not in cached entity
                        aired = null, // Not in cached entity
                        images = Images(
                            jpg = ImageJpg(
                                imageUrl = it.imageUrl
                            )
                        ),
                        trailer = null, // Not in cached entity
                        genres = emptyList(), // Not in cached entity
                        studios = emptyList(), // Not in cached entity
                        producers = emptyList(), // Not in cached entity
                        broadcast = null,
                    )
                }

                // Return cached data if available and not forcing refresh
                if (cachedDetail != null && !forceRefresh) {
                    emit(Resource.Success(cachedDetail))
                    return@flow
                }

                // Check network
                if (!networkHelper.isNetworkAvailable()) {
                    if (cachedDetail != null) {
                        emit(Resource.Success(cachedDetail, isFromCache = true))
                    } else {
                        emit(Resource.Error("No internet connection", isFromCache = true))
                    }
                    return@flow
                }

                // Fetch from network
                val response = apiService.getAnimeById(malId)

                if (response.isSuccessful) {
                    val animeDetail = response.body()?.toAnimeDetail()
                    if (animeDetail != null) {
                        // Save basic anime info to cache
                        val anime = animeDetail.toBasicAnime()
                        animeDao.insertAnime(anime.toAnimeEntity())

                        emit(Resource.Success(animeDetail))
                    } else {
                        emit(Resource.Error("Anime not found"))
                    }
                } else {
                    emit(Resource.Error("Failed to fetch anime details: ${response.message()}"))
                }
            } catch (e: Exception) {
                emit(Resource.Error("Error: ${e.message ?: "Unknown error"}"))
            }
        }

    suspend fun toggleFavorite(malId: Int) {
        val anime = animeDao.getAnimeById(malId)
        anime?.let {
            val updatedAnime = it.copy(isFavorite = !it.isFavorite)
            animeDao.updateAnime(updatedAnime)
        }
    }

    fun getFavorites(): Flow<List<Anime>> {
        return animeDao.getFavoriteAnime().transform { list ->
            emit(list.map { it.toAnime() })
        }
    }
}