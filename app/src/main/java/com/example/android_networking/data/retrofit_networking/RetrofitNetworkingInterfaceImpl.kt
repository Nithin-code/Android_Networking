package com.example.android_networking.data.retrofit_networking

import com.example.android_networking.domain.network_data.products_data.RandomProductsData
import com.example.android_networking.domain.retrofit_networking.RetrofitNetworkingInterface

class RetrofitNetworkingInterfaceImpl : RetrofitNetworkingInterface {

    override suspend fun getRandomProductsData(
        page: Int,
        limit: Int
    ): RandomProductsData {

        return RetrofitModule.apiService.getRandomProductsData()

    }


}