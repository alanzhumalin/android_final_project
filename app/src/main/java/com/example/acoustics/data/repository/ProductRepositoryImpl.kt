package com.example.acoustics.data.repository

import com.example.acoustics.data.mapper.toDomain
import com.example.acoustics.data.remote.api.ProductApi
import com.example.acoustics.domain.model.Product
import com.example.acoustics.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val productApi: ProductApi
) : ProductRepository {
    override suspend fun getProducts(): List<Product> {
        return productApi
            .getProducts(page = 1, limit = 20)
            .products
            .map { it.toDomain() }
    }

    override suspend fun getProductById(id: Long): Product {
        return productApi.getProductById(id).toDomain()
    }

    override suspend fun incrementView(id: Long) {
        productApi.incrementView(id)
    }

    override suspend fun searchProducts(
        name: String?,
        brandId: Int?,
        categoryId: Int?,
        minPrice: Double?,
        maxPrice: Double?,
        sortBy: String?,
        order: String?,
        page: Int,
        limit: Int
    ): List<Product> {
        return productApi.searchProducts(
            brandId = brandId,
            categoryId = categoryId,
            name = name,
            minPrice = minPrice,
            maxPrice = maxPrice,
            sortBy = sortBy,
            order = order,
            page = page,
            limit = limit
        ).products.map { it.toDomain() }
    }
}
