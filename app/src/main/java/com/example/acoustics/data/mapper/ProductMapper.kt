package com.example.acoustics.data.mapper

import com.example.acoustics.core.constants.ApiConstants
import com.example.acoustics.data.remote.dto.product.ProductDto
import com.example.acoustics.domain.model.Product

fun ProductDto.toDomain(): Product {
    val mediaPath = this.media?.firstOrNull()?.mediaUrl ?: ""

    val photoFullUrl = when {
        mediaPath.isBlank() -> ""
        mediaPath.startsWith("http", ignoreCase = true) -> mediaPath
        else -> ApiConstants.IMAGE_URL.trimEnd('/') + mediaPath
    }

    val brandImageFullUrl = when {
        brand?.imageUrl.isNullOrBlank() -> ""
        brand.imageUrl.startsWith("http", ignoreCase = true) -> brand.imageUrl
        else -> ApiConstants.IMAGE_URL.trimEnd('/') + brand.imageUrl
    }

    val categoryImageFullUrl = when {
        category?.imageUrl.isNullOrBlank() -> ""
        category.imageUrl.startsWith("http", ignoreCase = true) -> category.imageUrl
        else -> ApiConstants.IMAGE_URL.trimEnd('/') + category.imageUrl
    }

    return Product(
        id = id,
        name = name,
        price = price,
        brand = brand?.name ?: "",
        category = category?.name ?: "",
        views = views,
        photoImage = photoFullUrl,
        brandImage = brandImageFullUrl,
        categoryImage = categoryImageFullUrl,
        description = description?: ""
    )
}
