package com.example.accessoriesshop.data

import android.content.Context
import androidx.room.Room
import com.example.accessoriesshop.data.local.AppDatabase
import com.example.accessoriesshop.data.local.ProductDao

object DatabaseModule {
    private var database: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        if (database == null) {
            database = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "accessories_database"
            ).build()
        }
        return database!!
    }

    fun getProductDao(context: Context): ProductDao {
        return getDatabase(context).productDao()
    }
}