package com.example.acoustics.domain.usecase.auth

import com.example.acoustics.domain.repository.AuthRepository
import javax.inject.Inject

class RefreshTokenUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        refreshToken: String
    )
    {
        authRepository.refreshToken(refreshToken)
    }
}
