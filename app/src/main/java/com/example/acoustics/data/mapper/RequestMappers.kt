package com.example.acoustics.data.mapper

import com.example.acoustics.core.constants.ApiConstants
import com.example.acoustics.data.remote.dto.request.MyRequestDto
import com.example.acoustics.domain.model.Request
import com.example.acoustics.domain.model.RequestItem

fun MyRequestDto.toDomain(): Request {
    return Request(
        id = id,
        address = address,
        comments = comments,
        createdAt = createdAt,
        status = status,
        total = total,
        items = items.map { item ->
            val p = item.product

            val mediaPath = p.media.firstOrNull()?.mediaUrl.orEmpty()
            val productImageFullUrl = when {
                mediaPath.isBlank() -> null
                mediaPath.startsWith("http", true) -> mediaPath
                else -> ApiConstants.IMAGE_URL.trimEnd('/') + mediaPath
            }

            val brandImageFullUrl = when {
                p.brand.imageUrl.isBlank() -> ""
                p.brand.imageUrl.startsWith("http", true) -> p.brand.imageUrl
                else -> ApiConstants.IMAGE_URL.trimEnd('/') + p.brand.imageUrl
            }

            val categoryImageFullUrl = when {
                p.category.imageUrl.isBlank() -> ""
                p.category.imageUrl.startsWith("http", true) -> p.category.imageUrl
                else -> ApiConstants.IMAGE_URL.trimEnd('/') + p.category.imageUrl
            }

            RequestItem(
                id = item.id,
                count = item.count,
                price = item.price,
                productId = item.productId,

                productName = p.name,
                productDescription = p.description,
                productPrice = p.price,
                productViews = p.viewCount,

                brandId = p.brand.id,
                brandName = p.brand.name,
                brandImageUrl = brandImageFullUrl,

                categoryId = p.category.id,
                categoryName = p.category.name,
                categoryImageUrl = categoryImageFullUrl,

                productImageUrl = productImageFullUrl
            )
        }
    )
}
