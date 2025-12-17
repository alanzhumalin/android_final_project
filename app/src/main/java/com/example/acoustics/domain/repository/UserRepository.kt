package com.example.acoustics.domain.repository
import com.example.acoustics.domain.model.User

interface UserRepository {
    suspend fun getMyProfile(): User
}
