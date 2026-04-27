package com.example.android_networking.data.retrofit_networking

import okhttp3.Interceptor
import okhttp3.Response

class CustomInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain
            .request()
            .newBuilder()
//            .addHeader()
            .build()
        return chain.proceed(request)
    }

}