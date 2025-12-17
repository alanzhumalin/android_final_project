package com.example.acoustics.data.repository

import com.example.acoustics.data.mapper.toDomain
import com.example.acoustics.data.remote.api.CityApi
import com.example.acoustics.domain.model.City
import com.example.acoustics.domain.repository.CityRepository
import javax.inject.Inject

class CityRepositoryImpl @Inject constructor(
    private val api: CityApi
) : CityRepository {
    override suspend fun getCities(): List<City> =
        api.getCities().map { it.toDomain() }
}
