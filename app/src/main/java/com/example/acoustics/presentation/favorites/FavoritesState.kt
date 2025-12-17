package com.example.acoustics.presentation.favorites
import com.example.acoustics.domain.model.Product

data class FavoritesState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val error: String? = null
)
