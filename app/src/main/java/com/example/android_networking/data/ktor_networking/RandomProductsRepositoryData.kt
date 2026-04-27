package com.example.android_networking.data.ktor_networking

import com.example.android_networking.data.result_wrapper.mapToNetworkError
import com.example.android_networking.domain.network_data.products_data.RandomProductsData
import com.example.android_networking.domain.result_wrapper.ResponseWrapper
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class RandomProductsRepositoryData(
    val client: HttpClient = KtorModule.client
) {

    private val url = "https://api.freeapi.app/api/v1/public/randomproducts"

    suspend fun getRandomProductsData(page: Int=1, limit: Int = 10) : RandomProductsData {
        return try {
            val response = client.get(
                urlString = url,
                block = {
                    parameter("page",page.toString())
                    parameter("limit",limit.toString())
                }
            )
            if (response.status.value != 200){
                throw Throwable()
            }else{
                response.body()
            }
        }catch (t : Throwable) {
            throw t
        }
    }

}