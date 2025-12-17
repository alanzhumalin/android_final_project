package com.example.acoustics.domain.usecase.product

import com.example.acoustics.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductByIdUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: Long) =
        repository.getProductById(id)
}
