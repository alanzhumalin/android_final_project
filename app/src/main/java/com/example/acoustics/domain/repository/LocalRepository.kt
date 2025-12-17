package com.example.acoustics.domain.repository

interface LocalRepository {

    suspend fun isLoggedIn(): Boolean

    suspend fun clearAll()

    suspend fun addToFavorites(productId: Long)

    suspend fun removeFromFavorites(productId: Long)

    suspend fun getFavorites(): List<Long>
}
