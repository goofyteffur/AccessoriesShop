package com.example.accessoriesshop.data.remote

import retrofit2.http.GET
import retrofit2.http.Path

interface ProductApi {
    // Запрос на получение товаров по категории
    // категории "womens-bags" (сумки) и "womens-jewellery" (украшения)
    @GET("products/category/{category}")
    suspend fun getProductsByCategory(@Path("category") category: String): ProductResponse
}