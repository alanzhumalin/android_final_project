package com.example.acoustics.data.remote.dto.request

import com.google.gson.annotations.SerializedName

data class MyRequestDto(
    @SerializedName("id") val id: Long,
    @SerializedName("address") val address: String,
    @SerializedName("comments") val comments: String,
    @SerializedName("created_at") val createdAt: String,
    @SerializedName("status") val status: String,
    @SerializedName("total") val total: Long,
    @SerializedName("items") val items: List<MyRequestItemDto>
)

data class MyRequestItemDto(
    @SerializedName("id") val id: Long,
    @SerializedName("count") val count: Int,
    @SerializedName("price") val price: Long,
    @SerializedName("product_id") val productId: Long,
    @SerializedName("product") val product: MyRequestProductDto
)

data class MyRequestProductDto(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String,
    @SerializedName("price") val price: Long,
    @SerializedName("view_count") val viewCount: Long,
    @SerializedName("description") val description: String,
    @SerializedName("brand") val brand: MyBrandDto,
    @SerializedName("category") val category: MyCategoryDto,
    @SerializedName("media") val media: List<MyMediaDto>
)

data class MyBrandDto(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String,
    @SerializedName("image_url") val imageUrl: String
)

data class MyCategoryDto(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String,
    @SerializedName("image_url") val imageUrl: String
)

data class MyMediaDto(
    @SerializedName("media_type") val mediaType: String,
    @SerializedName("media_url") val mediaUrl: String,
    @SerializedName("product_id") val productId: Long
)
