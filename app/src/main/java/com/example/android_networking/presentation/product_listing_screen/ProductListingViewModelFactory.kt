package com.example.android_networking.presentation.product_listing_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.android_networking.domain.ktor_networking.KtorNetworkingInterface

class ProductListingViewModelFactory(
    private val ktorNetworkingInterface: KtorNetworkingInterface
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ProductListingViewModel(ktorNetworkingInterface) as T
    }

}