package com.example.acoustics.domain.model

data class Request(
    val id: Long,
    val address: String,
    val comments: String,
    val createdAt: String,
    val status: String,
    val total: Long,
    val items: List<RequestItem>
)

data class RequestItem(
    val id: Long,
    val count: Int,
    val price: Long,
    val productId: Long,
    val productName: String,
    val productDescription: String,
    val productPrice: Long,
    val productViews: Long,
    val brandId: Long,
    val brandName: String,
    val brandImageUrl: String,
    val categoryId: Long,
    val categoryName: String,
    val categoryImageUrl: String,
    val productImageUrl: String?
)
