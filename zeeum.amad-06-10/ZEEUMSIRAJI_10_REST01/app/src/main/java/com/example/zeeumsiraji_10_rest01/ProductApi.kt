package com.example.zeeumsiraji_10_rest01


import retrofit2.http.GET

interface ProductApi {
    @GET("products")   // endpoint remains "products"
    suspend fun getProducts(): List<Product>
}

