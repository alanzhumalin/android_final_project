package com.example.acoustics.domain.repository
import com.example.acoustics.domain.model.Product

interface ProductRepository {

    suspend fun getProducts(): List<Product>

    suspend fun getProductById(id: Long): Product
    suspend fun incrementView(id: Long)

    suspend fun searchProducts(
        name: String?,
        brandId: Int? = null,
        categoryId: Int? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null,
        sortBy: String? = null,
        order: String? = null,
        page: Int = 1,
        limit: Int = 20
    ): List<Product>

}
