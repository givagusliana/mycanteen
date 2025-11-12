// com.example.tbptb/MenuItem.kt
package com.example.tbptb

data class MenuItem(
    val id: Int,
    val image: Int, // R.drawable.xxx
    val title: String,
    val price: Int,
    val quantity: Int = 0
)