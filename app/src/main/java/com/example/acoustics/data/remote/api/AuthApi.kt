package com.example.acoustics.data.remote.api

import com.example.acoustics.data.remote.dto.auth.LoginRequestDto
import com.example.acoustics.data.remote.dto.auth.RefreshRequestDto
import com.example.acoustics.data.remote.dto.auth.RegisterRequestDto
import com.example.acoustics.data.remote.dto.auth.TokenPairDto
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body body: LoginRequestDto): TokenPairDto

    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequestDto): TokenPairDto
    
    @POST("auth/refresh")
    suspend fun refresh(@Body body: RefreshRequestDto): TokenPairDto
}
