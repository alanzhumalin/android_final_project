package com.example.acoustics.data.repository

import com.example.acoustics.data.mapper.toDomain
import com.example.acoustics.data.remote.api.UserApi
import com.example.acoustics.domain.model.User
import com.example.acoustics.domain.repository.ProfileRepository
import javax.inject.Inject

class ProfileRepositoryImpl @Inject constructor(
    private val userApi: UserApi
) : ProfileRepository {

    override suspend fun getMyProfile(): User {
        val response = userApi.getMyProfile()
        return response.toDomain()
    }

}
