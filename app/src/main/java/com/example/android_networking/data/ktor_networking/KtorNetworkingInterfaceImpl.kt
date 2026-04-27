package com.example.android_networking.data.ktor_networking

import com.example.android_networking.domain.ktor_networking.KtorNetworkingInterface
import com.example.android_networking.domain.network_data.products_data.RandomProductsData
import com.example.android_networking.domain.result_wrapper.ResponseWrapper

class KtorNetworkingInterfaceImpl(
    private val randomProductsRepository: RandomProductsRepository
) : KtorNetworkingInterface {
    override suspend fun getRandomProductsData(
        page: Int,
        limit: Int
    ): ResponseWrapper<RandomProductsData> {
        return randomProductsRepository.getRandomProductsData(page,limit)
    }
}