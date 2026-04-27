package com.example.android_networking.domain.network_data.article_data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TopHeadLinesData(
    @SerialName("status")
    val status: String,
    @SerialName("totalResults")
    val totalResults: Int,
    @SerialName("articles")
    val articlesList : List<Article>
){
    companion object {
        val EMPTY_DATA = TopHeadLinesData("",0,emptyList())
    }
}
