package com.example.job_1.model

import com.google.gson.annotations.SerializedName

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    @SerializedName("category") val category: Any?, // depends on API shape; keep generic
    @SerializedName("images") val images: List<String>?
)
