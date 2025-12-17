package com.example.acoustics.domain.usecase.city

import com.example.acoustics.domain.repository.CityRepository
import javax.inject.Inject

class GetCitiesUseCase @Inject constructor(
    private val repo: CityRepository
) {
    suspend operator fun invoke() = repo.getCities()
}
