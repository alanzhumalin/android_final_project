package com.example.acoustics.domain.usecase.local

import com.example.acoustics.domain.repository.LocalRepository
import javax.inject.Inject

class IsFavoriteUseCase @Inject constructor(
    private val repository: LocalRepository
) {
    suspend operator fun invoke(productId: Long) =
        repository.getFavorites().contains(productId)
}
