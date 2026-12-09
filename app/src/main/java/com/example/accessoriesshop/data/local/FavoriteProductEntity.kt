package com.example.accessoriesshop.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteProductEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val price: Double,
    val imageUrl: String
)