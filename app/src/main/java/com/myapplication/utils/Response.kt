package com.myapplication.utils

sealed class Response<out T> {
    data class Success<T>(val data: T): Response<T>()
    data class Error(val error : String) : Response<Nothing>()
    object Loading : Response<Nothing>()
}