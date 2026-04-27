package com.example.android_networking.data.retrofit_networking

class ScreenState<out T> {

    val name : T? = null

}

fun main() {
    val screenState = ScreenState<String>()
}