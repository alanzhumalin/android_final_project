package com.example.acoustics.domain.usecase.product

import com.example.acoustics.domain.repository.ProductRepository
import javax.inject.Inject

class SearchProductsUseCase @Inject constructor(
    private val repo: ProductRepository
) {
    suspend operator fun invoke(
        name: String?,
        brandId: Int? = null,
        categoryId: Int? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null,
        sortBy: String? = null,
        order: String? = null,
        page: Int = 1,
        limit: Int = 20
    ) = repo.searchProducts(
        name = name,
        brandId = brandId,
        categoryId = categoryId,
        minPrice = minPrice,
        maxPrice = maxPrice,
        sortBy = sortBy,
        order = order,
        page = page,
        limit = limit
    )
}
