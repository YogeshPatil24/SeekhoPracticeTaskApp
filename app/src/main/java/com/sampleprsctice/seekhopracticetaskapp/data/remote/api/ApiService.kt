package com.sampleprsctice.seekhopracticetaskapp.data.remote.api

import com.emotionsbasedai.seekhopracticetaskapp.BuildConfig
import com.sampleprsctice.seekhopracticetaskapp.data.remote.dto.AnimeDto
import com.sampleprsctice.seekhopracticetaskapp.data.remote.dto.AnimeResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("v4/top/anime")
    suspend fun getTopAnime(): Response<AnimeResponseDto>

    @GET("v4/anime/{id}")
    suspend fun getAnimeById(@Path("id") id: Int): Response<AnimeDto>

    companion object {
        const val BASE_URL = BuildConfig.BASE_URL
    }
}