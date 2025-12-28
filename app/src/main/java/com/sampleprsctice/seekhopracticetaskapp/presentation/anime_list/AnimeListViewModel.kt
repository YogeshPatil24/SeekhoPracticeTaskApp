package com.sampleprsctice.seekhopracticetaskapp.presentation.anime_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sampleprsctice.seekhopracticetaskapp.data.repository.AnimeRepository
import com.sampleprsctice.seekhopracticetaskapp.domain.model.Anime
import com.sampleprsctice.seekhopracticetaskapp.presentation.common.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@HiltViewModel
class AnimeListViewModel @Inject constructor(
    private val repository: AnimeRepository
) : ViewModel() {

    private val _animeState = MutableStateFlow<Resource<List<Anime>>>(Resource.Loading())
    val animeState: StateFlow<Resource<List<Anime>>> = _animeState

    init {
        loadAnime()
    }

    fun loadAnime(forceRefresh: Boolean = false) {
        viewModelScope.launch {
            repository.getTopAnime(forceRefresh).collectLatest { result ->
                _animeState.value = result
            }
        }
    }

    fun toggleFavorite(anime: Anime) {
        viewModelScope.launch {
            repository.toggleFavorite(anime.malId)
//            loadAnime()
        }
    }

    fun refresh() {
        loadAnime(forceRefresh = true)
    }
}