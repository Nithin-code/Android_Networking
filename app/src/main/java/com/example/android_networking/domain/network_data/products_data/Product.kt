package com.example.android_networking.domain.network_data.products_data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Product(
    @SerialName("id")
    val id: Int,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String,
    @SerialName("price")
    val price: Int,
    @SerialName("discountPercentage")
    val discountPercentage: Float,
    @SerialName("rating")
    val rating: Float,
    @SerialName("stock")
    val stock: Int,
    @SerialName("brand")
    val brand: String,
    @SerialName("images")
    val images: List<String>
)
