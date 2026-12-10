package com.example.accessoriesshop.data.repository

import android.content.Context
import com.example.accessoriesshop.data.NetworkModule
import com.example.accessoriesshop.data.local.FavoriteProductEntity
import com.example.accessoriesshop.data.DatabaseModule
import com.example.accessoriesshop.domain.model.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProductRepository(private val context: Context) {

    // 1. Получение товаров из интернета
    suspend fun getProductsFromNetwork(): List<Product> {
        val response = NetworkModule.api.getProductsByCategory("womens-bags")
        // Превращаем DTO из сети в нашу доменную модель Product
        return response.products.map { dto ->
            Product(
                id = dto.id,
                title = dto.title,
                price = dto.price,
                imageUrl = dto.imageUrl,
                description = dto.description
            )
        }
    }

    // 2. Получение избранного из базы
    fun getFavoritesFromDb(): Flow<List<Product>> {
        val dao = DatabaseModule.getProductDao(context)
        return dao.getFavorites().map { entities ->
            entities.map { entity ->
                Product(
                    id = entity.id,
                    title = entity.title,
                    price = entity.price,
                    imageUrl = entity.imageUrl,
                    isFavorite = true
                )
            }
        }
    }

    // 3. Добавление/удаление из избранного
    suspend fun toggleFavorite(product: Product) {
        val dao = DatabaseModule.getProductDao(context)
        if (product.isFavorite) {
            dao.removeFromFavorites(product.id)
        } else {
            dao.addToFavorites(
                FavoriteProductEntity(
                    id = product.id,
                    title = product.title,
                    price = product.price,
                    imageUrl = product.imageUrl
                )
            )
        }
    }
}