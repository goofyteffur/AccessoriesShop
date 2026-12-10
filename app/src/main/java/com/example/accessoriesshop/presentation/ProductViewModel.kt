package com.example.accessoriesshop.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.accessoriesshop.data.repository.ProductRepository
import com.example.accessoriesshop.domain.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.*

class ProductViewModel(private val context: Context) : ViewModel() {

    private val repository = ProductRepository(context)

    // Состояние списка товаров (для каталога)
    private val _products = MutableStateFlow<List<Product>>(emptyList())


    // Состояние избранного (для отдельного экрана)
    private val _favorites = MutableStateFlow<List<Product>>(emptyList())
    val favorites: StateFlow<List<Product>> = _favorites.asStateFlow()

    // Состояние поискового запроса
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val products: StateFlow<List<Product>> = combine(_products, _searchQuery) { products, query ->
        if (query.isBlank()) {
            products
        } else {
            products.filter { it.title.contains(query, ignoreCase = true) }
        }
    }.stateIn(
        scope = viewModelScope,
        started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Функция обновления поиска
    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }
    init {
        loadProducts()
        loadFavorites()
    }

    // Загрузка товаров из сети
    fun loadProducts() {
        viewModelScope.launch {
            try {
                val result = repository.getProductsFromNetwork()
                // Проверяем, что товар уже в избранном, чтобы поставить сердечко
                val favoritesList = _favorites.value
                _products.value = result.map { product ->
                    val isFav = favoritesList.any { it.id == product.id }
                    product.copy(isFavorite = isFav)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    // Загрузка избранного из базы
    private fun loadFavorites() {
        viewModelScope.launch {
            repository.getFavoritesFromDb().collect { favList ->
                _favorites.value = favList
                // Обновляем состояние сердечек в каталоге
                _products.value = _products.value.map { product ->
                    val isFav = favList.any { it.id == product.id }
                    product.copy(isFavorite = isFav)
                }
            }
        }
    }

    // Переключение избранного
    fun toggleFavorite(product: Product) {
        viewModelScope.launch {
            repository.toggleFavorite(product)
        }
    }
}