package com.example.android_networking.presentation.product_listing_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android_networking.data.ktor_networking.RandomProductsRepositoryData
import com.example.android_networking.domain.ktor_networking.KtorNetworkingInterface
import com.example.android_networking.domain.network_data.products_data.RandomProductsData
import com.example.android_networking.domain.result_wrapper.ResponseWrapper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductListingViewModel(
    private val ktorNetworkingInterface : KtorNetworkingInterface,
    private val randomProductsRepositoryData : RandomProductsRepositoryData
) : ViewModel() {
    private val _screenState = MutableStateFlow<ResponseWrapper<RandomProductsData>>(
        value = ResponseWrapper.Idle
    )
    private val uiData = ProductListingUiData()

    val uiFlow = flow<ProductListingUiData> {
        val response = randomProductsRepositoryData.getRandomProductsData()
    }.onStart {
        emit(uiData.copy(isLoading = true))
    }.map {

    }
    val screenState = _screenState.asStateFlow()
    init {
        getRandomProductsData()
    }
    private fun getRandomProductsData(
        page: Int = 1,
        limit: Int = 10
    ) {
        viewModelScope.launch {

            _screenState.update {
                ResponseWrapper.Loading
            }

            val response = ktorNetworkingInterface.getRandomProductsData(page,limit)

            _screenState.update {
                response
            }

        }
    }

}