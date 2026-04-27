package com.example.android_networking.data.okHttp_networking

import com.example.android_networking.domain.network_data.products_data.RandomProductsData
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import okhttp3.Dispatcher
import okhttp3.HttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response

class NetworkService(
    private val client: OkHttpClient
) {

    private val json = Json { ignoreUnknownKeys = true }
    suspend fun getRandomProductsData(page: Int=1, limit: Int = 10) : RandomProductsData {
        return withContext(Dispatchers.IO){
            val url = HttpUrl.Builder()
                .scheme("https")
                .host("api.freeapi.app")
                .addPathSegments("api/v1/public/randomproducts")
                .addQueryParameter("page",page.toString())
                .addQueryParameter("limit",limit.toString())
                .build()

            val request = Request
                .Builder()
                .url(url)
//                .addHeader("","")
                .build()

            try {
                val response = client.newCall(request).execute()
                val body = response.body?.string()
                println("response body is $body")
                if (body.isNullOrEmpty()) RandomProductsData(-1,null,true)
                else{
                    json.decodeFromString<RandomProductsData>(body)
                }
            }catch (t : Exception) {
                t.printStackTrace()
                RandomProductsData(-1,null,false)
            }
        }
    }

}