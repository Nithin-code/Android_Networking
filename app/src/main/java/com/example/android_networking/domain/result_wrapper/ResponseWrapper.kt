package com.example.android_networking.domain.result_wrapper

sealed interface ResponseWrapper<out T> {

    data object Idle : ResponseWrapper<Nothing>

    data object Loading : ResponseWrapper<Nothing>

    data class Success<T>(val result: T) : ResponseWrapper<T>

    data class Failure(val error: Error) : ResponseWrapper<Nothing>

}

