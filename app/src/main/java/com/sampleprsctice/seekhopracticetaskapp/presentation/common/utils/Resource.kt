package com.sampleprsctice.seekhopracticetaskapp.presentation.common.utils

sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null,
    val isFromCache: Boolean = false
) {
    class Success<T>(data: T?, isFromCache: Boolean = false) :
        Resource<T>(data, isFromCache = isFromCache)

    class Error<T>(message: String, data: T? = null, isFromCache: Boolean = false) :
        Resource<T>(data, message, isFromCache)

    class Loading<T>(data: T? = null) : Resource<T>(data)
}