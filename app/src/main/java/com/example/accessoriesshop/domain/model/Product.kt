package com.example.accessoriesshop.domain.model

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val imageUrl: String,
    val description: String = "",
    val isFavorite: Boolean = false
)