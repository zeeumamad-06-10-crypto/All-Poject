package com.example.zeeumsiraji_10_rest01


import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException

sealed class ProductUiState {
    object Loading : ProductUiState()
    data class Success(val products: List<Product>) : ProductUiState()
    data class Error(val message: String) : ProductUiState()
}

class ProductViewModel : ViewModel() {

    private val api = Retrofit.Builder()
        .baseUrl("https://api.escuelajs.co/api/v1/") // EscuelaJS API
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ProductApi::class.java)

    private val repo = ProductRepository(api)

    var uiState by mutableStateOf<ProductUiState>(ProductUiState.Loading)
        private set

    init {
        loadProducts()
    }

    // Function to load products with error handling
    fun loadProducts() {
        viewModelScope.launch {
            uiState = ProductUiState.Loading
            try {
                val products = repo.fetchProducts()
                uiState = ProductUiState.Success(products)
            } catch (e: IOException) {
                // Network or connectivity error
                uiState = ProductUiState.Error("No internet connection. Tap Retry.")
            } catch (e: Exception) {
                uiState = ProductUiState.Error("Failed to load products. Tap Retry.")
            }
        }
    }
}
