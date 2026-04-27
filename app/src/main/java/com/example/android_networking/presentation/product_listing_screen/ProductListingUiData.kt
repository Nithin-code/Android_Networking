package com.example.android_networking.presentation.product_listing_screen

import com.example.android_networking.domain.network_data.products_data.Product
import com.example.android_networking.domain.result_wrapper.Error

data class ProductListingUiData(
    val isLoading: Boolean = false,
    val productsList: List<Product> = emptyList(),
    val error: Error? = null
)