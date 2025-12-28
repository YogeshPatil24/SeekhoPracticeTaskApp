package com.sampleprsctice.seekhopracticetaskapp.presentation.anime_detail

import android.util.Log
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sampleprsctice.seekhopracticetaskapp.data.repository.AnimeRepository
import com.sampleprsctice.seekhopracticetaskapp.domain.model.AnimeDetail
import com.sampleprsctice.seekhopracticetaskapp.presentation.common.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@HiltViewModel
class AnimeDetailViewModel @Inject constructor(
    private val repository: AnimeRepository
) : ViewModel() {

    private val _animeDetailState = MutableStateFlow<Resource<AnimeDetail>>(Resource.Loading())
    val animeDetailState: StateFlow<Resource<AnimeDetail>> = _animeDetailState

    fun loadAnimeDetail(malId: Int, forceRefresh: Boolean = false) {
        viewModelScope.launch {
            repository.getAnimeById(malId, forceRefresh).collectLatest { result ->
                Log.d("DetailDebug", "loadAnimeDetail: $result")
                _animeDetailState.value = result
            }
        }
    }

    fun refresh(malId: Int) {
        loadAnimeDetail(malId, forceRefresh = true)
    }
}