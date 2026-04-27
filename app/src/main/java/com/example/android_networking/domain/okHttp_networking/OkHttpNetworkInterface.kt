package com.example.android_networking.domain.okHttp_networking

import com.example.android_networking.domain.network_data.products_data.RandomProductsData

interface OkHttpNetworkInterface {

    suspend fun getRandomProductsData(page: Int=1, limit: Int = 10) : RandomProductsData

}