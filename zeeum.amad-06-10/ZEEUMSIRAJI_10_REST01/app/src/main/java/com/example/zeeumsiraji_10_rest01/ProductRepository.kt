package com.example.zeeumsiraji_10_rest01


import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProductRepository(private val api: ProductApi) {
    suspend fun fetchProducts(): List<Product> = withContext(Dispatchers.IO) {
        api.getProducts()
    }
}
