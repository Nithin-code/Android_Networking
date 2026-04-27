package com.example.android_networking.data.okHttp_networking

import com.example.android_networking.data.retrofit_networking.CustomInterceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

object OKHttpModule {
    private val okHttpLoggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient
        .Builder()
        .addInterceptor(okHttpLoggingInterceptor)
        .addInterceptor(CustomInterceptor())
        .build()

    val service: NetworkService by lazy {
        NetworkService(client)
    }

}