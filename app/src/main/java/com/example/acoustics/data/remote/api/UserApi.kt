package com.example.acoustics.data.remote.api

import com.example.acoustics.data.remote.dto.user.UserResponseDto
import retrofit2.http.GET

interface UserApi {
    @GET("user/me")
    suspend fun getMyProfile(): UserResponseDto

}
