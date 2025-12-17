package com.example.acoustics.domain.usecase.local
import com.example.acoustics.domain.repository.LocalRepository
import javax.inject.Inject

class GetFavoritesUseCase @Inject constructor(
    private val localRepository: LocalRepository
) {

    suspend operator fun invoke(): List<Long> {
        return localRepository.getFavorites()
    }
}
