package com.example.android_networking.data.retrofit_networking

import com.example.android_networking.domain.network_data.products_data.RandomProductsData
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("randomproducts")
    suspend fun getRandomProductsData(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ) : RandomProductsData

}