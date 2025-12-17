package com.example.acoustics.presentation.auth.register

import com.example.acoustics.domain.model.City

data class RegisterState(
    val name: String = "",
    val surname: String = "",
    val phone: String = "",
    val password: String = "",
    val cities: List<City> = emptyList(),
    val selectedCity: City? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
)
