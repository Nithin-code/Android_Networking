package com.example.android_networking.domain.result_wrapper

import io.ktor.http.HttpMessage

sealed interface NetworkError : Error {

    // No Internet
    data object NoInternet : NetworkError

    // Timeout
    data object Timeout : NetworkError

    // Unauthorized (401)
    data object Unauthorized : NetworkError

    // Forbidden (403)
    data object Forbidden : NetworkError

    // Not Found (404)
    data object NotFound : NetworkError

    //  Server error (5xx)
    data class ServerError(val code: Int) : NetworkError

    // Bad request (400)
    data class BadRequest(val message: String? = null) : NetworkError

    // Unknown API error
    data class ApiError(val code: Int, val message: String?) : NetworkError

    // Fallback
    data class Unknown(val throwable: Throwable) : NetworkError

}