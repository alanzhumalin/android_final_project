package com.example.acoustics.domain.usecase.user

import com.example.acoustics.domain.repository.UserRepository
import javax.inject.Inject

class GetMyProfileUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke() {
        userRepository.getMyProfile()
    }
}
