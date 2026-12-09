package com.example.accessoriesshop.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    // Получить все избранные товары (Flow для автоматического обновления)
    @Query("SELECT * FROM favorites")
    fun getFavorites(): Flow<List<FavoriteProductEntity>>

    // Добавить в избранное (если уже есть — заменить)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToFavorites(product: FavoriteProductEntity)

    // Удалить из избранного по id
    @Query("DELETE FROM favorites WHERE id = :productId")
    suspend fun removeFromFavorites(productId: Int)

    // Проверить, находится ли товар в избранном
    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE id = :productId)")
    suspend fun isFavorite(productId: Int): Boolean
}