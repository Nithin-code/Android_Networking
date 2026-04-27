package com.example.android_networking

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.android_networking.data.java_networking.JavaNetworkingRepositoryImpl
import com.example.android_networking.data.ktor_networking.KtorNetworkingInterfaceImpl
import com.example.android_networking.data.ktor_networking.RandomProductsRepository
import com.example.android_networking.data.okHttp_networking.OKHttpModule
import com.example.android_networking.data.okHttp_networking.OkHttpNetworkInterfaceImpl
import com.example.android_networking.data.retrofit_networking.RetrofitNetworkingInterfaceImpl
import com.example.android_networking.domain.network_data.products_data.RandomProductsData
import com.example.android_networking.presentation.product_listing_screen.ProductsListingScreen
import com.example.android_networking.ui.theme.Android_NetworkingTheme
import kotlin.time.measureTime

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android_NetworkingTheme {
                ProductsListingScreen()
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Column(modifier = Modifier.fillMaxSize().padding(innerPadding),
//                        verticalArrangement = Arrangement.Center) {
//                        var response by remember {
//                            mutableStateOf("")
//                        }
//                        var duration by remember {
//                            mutableStateOf("")
//                        }
//                        LaunchedEffect(Unit) {
//                            val time = measureTime {
//                                response = ""
//                            }
//                            duration = time.inWholeMilliseconds.toString()
//                        }
//                        Text(
//                            text = "Total items from service call is $response"
//                        )
//                        Spacer(modifier = Modifier.height(15.dp))
//                        Text(
//                            text = "Total Time Taken for service call is $duration"
//                        )
//                    }
//                }
            }
        }
    }
}

