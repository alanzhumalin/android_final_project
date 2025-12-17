package com.example.acoustics.data.remote.dto.product

import com.example.acoustics.domain.model.BrandDto
import com.example.acoustics.domain.model.CategoryDto
import com.google.gson.annotations.SerializedName

data class ProductDto(
    val id: Long,
    val name: String,
    val description: String?,
    val price: Double,
    @SerializedName("view_count")
    val views: Int,
    val brand: BrandDto?,
    val category: CategoryDto?,
    val media: List<MediaDto>?,
    @SerializedName("created_at")
    val createdAt: String?,
    @SerializedName("updated_at")
    val updatedAt: String?
)

data class ProductListResponseDto(
    val limit: Int,
    val page: Int,
    @SerializedName("total_count")
    val totalCount: Int,
    val products: List<ProductDto>
)
