package com.example.acoustics.domain.model

data class User(
    val id: Long,
    val name: String,
    val surname: String,
    val phone: String,
    val role: String,
    val city: City
)
