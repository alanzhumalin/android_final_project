package com.example.acoustics.domain.repository
import com.example.acoustics.domain.model.User

interface ProfileRepository {
    suspend fun getMyProfile(): User
}
