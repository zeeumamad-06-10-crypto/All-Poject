package com.example.zeeumsiraji_10_rest01


data class Product(
    val id: Int,
    val title: String,
    val price: Int,
    val description: String,
    val images: List<String>
)
