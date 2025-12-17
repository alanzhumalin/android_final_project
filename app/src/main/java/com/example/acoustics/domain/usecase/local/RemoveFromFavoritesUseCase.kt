package com.example.acoustics.domain.usecase.local

import com.example.acoustics.domain.repository.LocalRepository
import javax.inject.Inject

class RemoveFromFavoritesUseCase @Inject constructor(
    private val localRepository: LocalRepository
) {

    suspend operator fun invoke(productId: Long) {
        localRepository.removeFromFavorites(productId)
    }
}
