package com.example.android_networking.data.okHttp_networking

import com.example.android_networking.domain.network_data.products_data.RandomProductsData
import com.example.android_networking.domain.okHttp_networking.OkHttpNetworkInterface

class OkHttpNetworkInterfaceImpl(
    private val service: NetworkService
) : OkHttpNetworkInterface {
    override suspend fun getRandomProductsData(
        page: Int,
        limit: Int
    ): RandomProductsData {
        return service.getRandomProductsData(page,limit)
    }

}