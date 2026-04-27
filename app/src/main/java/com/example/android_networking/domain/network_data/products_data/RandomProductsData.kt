package com.example.android_networking.domain.network_data.products_data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RandomProductsData(
    @SerialName("statusCode")
    val statusCode: Int,
    @SerialName("data")
    val data: ProductInfo?,
    @SerialName("success")
    val success: Boolean
)
