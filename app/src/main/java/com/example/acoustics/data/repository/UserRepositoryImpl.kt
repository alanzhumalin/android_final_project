package com.example.acoustics.data.repository

import com.example.acoustics.data.mapper.toDomain
import com.example.acoustics.data.remote.api.UserApi
import com.example.acoustics.domain.model.User
import com.example.acoustics.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userApi: UserApi,
) : UserRepository {

    override suspend fun getMyProfile(): User {
        return userApi.getMyProfile().toDomain()
    }
}
