package com.example.acoustics.domain.usecase.profile

import com.example.acoustics.domain.repository.ProfileRepository
import javax.inject.Inject

class GetProfileUseCase @Inject constructor(
    private val repository: ProfileRepository
) {
    suspend operator fun invoke() = repository.getMyProfile()
}
