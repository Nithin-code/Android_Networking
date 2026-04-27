package com.example.android_networking.domain.network_data.products_data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductInfo(
    @SerialName("page")
    val page: Int,
    @SerialName("limit")
    val limit: Int,
    @SerialName("totalPages")
    val totalPages: Int,
    @SerialName("totalItems")
    val totalItems: Int,
    @SerialName("currentPageItems")
    val currentPageItems: Int,
    @SerialName("data")
    val data: List<Product>
)
