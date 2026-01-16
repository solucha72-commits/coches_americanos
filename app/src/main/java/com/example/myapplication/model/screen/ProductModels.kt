package com.example.myapplication.model

data class ProductsResponse(
    val products: List<Product>
)

data class Product(
    val id: Int,
    val title: String,
    val thumbnail: String
)
