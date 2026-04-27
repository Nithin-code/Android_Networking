package com.example.android_networking.domain.ktor_networking

import com.example.android_networking.domain.network_data.products_data.RandomProductsData
import com.example.android_networking.domain.result_wrapper.ResponseWrapper

interface KtorNetworkingInterface {
    suspend fun getRandomProductsData(page: Int=1, limit: Int = 10) : ResponseWrapper<RandomProductsData>
}