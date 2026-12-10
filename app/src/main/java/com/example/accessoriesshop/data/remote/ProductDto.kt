package com.example.accessoriesshop.data.remote

import com.squareup.moshi.Json

data class ProductResponse(
    @Json(name = "products") val products: List<ProductDto>
)

data class ProductDto(
    @Json(name = "id") val id: Int,
    @Json(name = "title") val title: String,
    @Json(name = "price") val price: Double,
    @Json(name = "thumbnail") val imageUrl: String,
    @Json(name = "category") val category: String,
    @Json(name = "description") val description: String //описание товара
)