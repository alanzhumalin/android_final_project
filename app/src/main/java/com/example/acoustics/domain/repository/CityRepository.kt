package com.example.acoustics.domain.repository
import com.example.acoustics.domain.model.City

interface CityRepository {
    suspend fun getCities(): List<City>
}
