package com.example.acoustics.data.remote.api

import com.example.acoustics.data.remote.dto.user.CityResponseDto
import retrofit2.http.GET

interface CityApi {
    @GET("city")
    suspend fun getCities(): List<CityResponseDto>
}
