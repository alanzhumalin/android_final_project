package com.example.acoustics.presentation.product.list

sealed interface ProductListEvent {
    data class OnProductClick(
        val productId: Long
    ) : ProductListEvent
    object OnRefresh : ProductListEvent
}
