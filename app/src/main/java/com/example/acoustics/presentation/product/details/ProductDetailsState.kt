package com.example.acoustics.presentation.product.details
import com.example.acoustics.domain.model.Product

data class ProductDetailsState(
    val isLoading: Boolean = false,
    val product: Product? = null,
    val isFavorite: Boolean = false,
    val error: String? = null
)

