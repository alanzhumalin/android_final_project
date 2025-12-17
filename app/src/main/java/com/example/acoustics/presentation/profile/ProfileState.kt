package com.example.acoustics.presentation.profile
import com.example.acoustics.domain.model.User

data class ProfileState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val error: String? = null
)
