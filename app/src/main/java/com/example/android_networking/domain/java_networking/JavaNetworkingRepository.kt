package com.example.android_networking.domain.java_networking

import com.example.android_networking.domain.network_data.article_data.TopHeadLinesData
import com.example.android_networking.domain.network_data.products_data.RandomProductsData

interface JavaNetworkingRepository {

    suspend fun getRandomProductsData(page: Int=1, limit: Int=10) : RandomProductsData

}