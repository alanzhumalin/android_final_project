package com.example.acoustics.domain.usecase.local

import com.example.acoustics.domain.repository.LocalRepository
import javax.inject.Inject

class IsLoggedInUseCase @Inject constructor(
    private val localRepository: LocalRepository
) {

    suspend operator fun invoke(): Boolean {
        return localRepository.isLoggedIn()
    }
}