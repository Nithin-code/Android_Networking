package com.example.android_networking.data.java_networking

import android.net.Uri
import com.example.android_networking.domain.java_networking.JavaNetworkingRepository
import com.example.android_networking.domain.network_data.NetworkConstants
import com.example.android_networking.domain.network_data.RestEndPoints
import com.example.android_networking.domain.network_data.article_data.TopHeadLinesData
import com.example.android_networking.domain.network_data.products_data.ProductInfo
import com.example.android_networking.domain.network_data.products_data.RandomProductsData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.net.URI
import javax.net.ssl.HttpsURLConnection
import androidx.core.net.toUri

class JavaNetworkingRepositoryImpl : JavaNetworkingRepository {

    private var connection : HttpsURLConnection? = null
    private var json = Json { ignoreUnknownKeys = true }
//    suspend fun getTopHeadLinesData(apiEndPoint: String): TopHeadLinesData {
//        return withContext(Dispatchers.IO) {
//
//            try {
//                val urlString = NetworkConstants.BASEURL + apiEndPoint
//                println(urlString)
//                val uri = URI.create(urlString).toURL()
//                connection = (uri.openConnection() as HttpsURLConnection).apply {
//                    // add headers here like AK key and other query parameters.
//                    setRequestProperty("country","us")
//                    setRequestProperty("apiKey","8f88bc6a4f9e491ab5dc892af7c24858")
//                    requestMethod = "GET"
//                    connectTimeout = 15000
//                    readTimeout = 15000
//                }
//                val responseCode = connection.responseCode
//                val stream = if (responseCode in 200..299) {
//                    connection.getInputStream()
//                }else{
//                    connection.errorStream
//                }
//                val response = stream.bufferedReader().use { it.readText() }
//                if (responseCode in 200..299) {
//                    Json.decodeFromString<TopHeadLinesData>(response)
//                }else{
//                    TopHeadLinesData.EMPTY_DATA
//                }
//            }catch (t : Exception){
//                println("Exception Caught...${t.message}")
//                TopHeadLinesData.EMPTY_DATA
//            }finally {
//                connection?.disconnect()
//            }
//        }
//    }

    override suspend fun getRandomProductsData(
        page: Int,
        limit: Int
    ): RandomProductsData {
        return withContext(Dispatchers.IO) {
            try {
                val urlString = NetworkConstants.BASEURL.toUri().buildUpon()
                    .appendPath(RestEndPoints.RandomProductsDataEndPoint)
                    .appendQueryParameter("page",page.toString())
                    .appendQueryParameter("limit",limit.toString())
                    .build().toString()
                val url = URI.create(urlString).toURL()
                connection = (url.openConnection() as HttpsURLConnection).apply {
                    requestMethod = "GET"
                    connectTimeout = 15_000
                    readTimeout = 15_000
                }
                println("final url is ${connection?.url}")
                val responseStr = connection?.getInputStream()?.bufferedReader()?.readText()
                if (responseStr.isNullOrEmpty()){
                    RandomProductsData(-1,null,true)
                }else{
                    json.decodeFromString<RandomProductsData>(responseStr)
                }
            }catch (t: Exception){
                t.printStackTrace()
                RandomProductsData(
                    statusCode = -1,
                    data = null,
                    success = false
                )
            }finally {
                connection?.disconnect()
            }
        }
    }
}