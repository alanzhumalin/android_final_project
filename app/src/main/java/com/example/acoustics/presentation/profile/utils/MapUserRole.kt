package com.example.acoustics.presentation.profile.utils

fun mapUserRole(role: String): String {
    return when (role.lowercase()) {
        "user" -> "User"
        "admin" -> "Admin"
        "seller" -> "Seller"
        else -> role.replaceFirstChar { it.uppercase() }
    }
}
