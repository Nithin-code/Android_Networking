package com.example.android_networking.data.result_wrapper

import com.example.android_networking.domain.result_wrapper.NetworkError
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.plugins.SocketTimeoutException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

fun mapToNetworkError(throwable: Throwable): NetworkError {

    return when(throwable) {
        is UnknownHostException -> {
            NetworkError.Timeout
        }
        is HttpRequestTimeoutException,is SocketTimeoutException -> NetworkError.Timeout

        is ClientRequestException -> {
            when(throwable.response.status.value) {
                400 -> NetworkError.BadRequest(throwable.message)
                401 -> NetworkError.Unauthorized
                403 -> NetworkError.Forbidden
                404 -> NetworkError.NotFound
                else -> {
                    NetworkError.Unknown(throwable)
                }
            }
        }

        is ServerResponseException -> NetworkError.ServerError(throwable.response.status.value)

        else -> {
            NetworkError.Unknown(throwable)
        }
    }

}