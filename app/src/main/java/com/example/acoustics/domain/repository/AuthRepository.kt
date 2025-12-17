package com.example.acoustics.domain.repository

interface AuthRepository {

    suspend fun login(
        phone: String,
        password: String
    )

    suspend fun register(
        name: String,
        surname: String,
        phone: String,
        password: String,
        cityId: Int
    )

    suspend fun refreshToken(
        refreshToken: String
    )

    suspend fun logout()
}
