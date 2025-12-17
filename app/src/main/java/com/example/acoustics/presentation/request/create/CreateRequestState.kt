package com.example.acoustics.presentation.request.create
import com.example.acoustics.domain.model.City
import com.example.acoustics.domain.model.Product

data class CreateRequestState(
    val isLoading: Boolean = false,
    val cities: List<City> = emptyList(),
    val selectedCity: City? = null,
    val address: String = "",
    val comments: String = "",
    val products: List<Product> = emptyList(),
    val counts: Map<Long, Int> = emptyMap(),
    val error: String? = null,
    val success: Boolean = false
)
