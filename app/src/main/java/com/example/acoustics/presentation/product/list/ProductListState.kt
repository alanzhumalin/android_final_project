package com.example.acoustics.presentation.product.list
import com.example.acoustics.domain.model.Product

data class ProductListState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val error: String? = null
)
