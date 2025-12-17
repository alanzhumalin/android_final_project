package com.example.acoustics.domain.usecase.auth

import com.example.acoustics.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(
        name: String,
        surname: String,
        phone: String,
        password: String,
        cityId: Int
    )
    {
        authRepository.register(
            name,
            surname,
            phone,
            password,
            cityId
        )
    }
}
