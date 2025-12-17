package com.example.acoustics.presentation.product.search
import com.example.acoustics.domain.model.Product

data class SearchState(
    val query: String = "",
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val error: String? = null
)
