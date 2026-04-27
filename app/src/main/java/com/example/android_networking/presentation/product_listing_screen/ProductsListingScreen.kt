package com.example.android_networking.presentation.product_listing_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.android_networking.data.ktor_networking.KtorNetworkingInterfaceImpl
import com.example.android_networking.data.ktor_networking.RandomProductsRepository
import com.example.android_networking.domain.result_wrapper.ResponseWrapper
import com.example.android_networking.presentation.full_page_screens.FullPageLoadingScreen
import com.example.android_networking.ui.theme.SurfaceBackground
import com.example.android_networking.ui.theme.TextPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsListingScreen(){

    val viewModel : ProductListingViewModel = viewModel(
        factory = ProductListingViewModelFactory(
            ktorNetworkingInterface = KtorNetworkingInterfaceImpl(
                randomProductsRepository = RandomProductsRepository()
            )
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Products List",
                        color = Color.Black
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = TextPrimary
                ),
                actions = {
                    Row {
                        IconButton(
                            onClick = {

                            },
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = Color.Transparent
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Favorite,
                                contentDescription = null,
                                tint = Color.Black
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        IconButton(
                            onClick = {

                            },
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = Color.Transparent
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = null,
                                tint = Color.Black
                            )
                        }
                    }
                }
            )
        },
    ) { paddingValues ->

        val screenState = viewModel.screenState.collectAsStateWithLifecycle()

        when(screenState.value) {
            is ResponseWrapper.Failure -> {

            }
            ResponseWrapper.Idle -> {

            }
            ResponseWrapper.Loading -> {
                FullPageLoadingScreen()
            }

            is ResponseWrapper.Success<*> -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .background(SurfaceBackground.copy(alpha = 0.9f)),
                    contentAlignment = Alignment.Center
                ) {

                    LazyColumn(
                        modifier = Modifier
                            .padding(top = 10.dp)
                            .padding(horizontal = 8.dp)
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        repeat(10) {
                            item {
                                ProductCard()
                            }
                        }
                    }

                }
            }
        }

    }

}


@Preview(showBackground = true)
@Composable
fun Prev() {
    ProductsListingScreen()
}