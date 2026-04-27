package com.example.android_networking.domain.retrofit_networking

import com.example.android_networking.domain.network_data.products_data.RandomProductsData

interface RetrofitNetworkingInterface {

    suspend fun getRandomProductsData(page: Int=1, limit: Int = 10) : RandomProductsData

}