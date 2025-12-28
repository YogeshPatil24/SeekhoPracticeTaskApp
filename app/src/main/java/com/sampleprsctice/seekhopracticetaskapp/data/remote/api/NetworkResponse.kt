package com.sampleprsctice.seekhopracticetaskapp.data.remote.api

import retrofit2.Response

sealed class NetworkResponse<out T> {
    data class Success<T>(val data: T) : NetworkResponse<T>()
    data class Error(val error: String) : NetworkResponse<Nothing>()
    object Loading : NetworkResponse<Nothing>()

    companion object {
        suspend fun <T> handleApiCall(apiCall: suspend () -> Response<T>): NetworkResponse<T> {
            return try {
                val response = apiCall()
                if (response.isSuccessful) {
                    response.body()?.let {
                        Success(it)
                    } ?: Error("Empty response body")
                } else {
                    Error("Error: ${response.code()} - ${response.message()}")
                }
            } catch (e: Exception) {
                Error("Network error: ${e.message}")
            }
        }
    }
}