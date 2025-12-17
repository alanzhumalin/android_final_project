package com.example.acoustics.data.remote.dto.product

import com.google.gson.annotations.SerializedName

data class MediaDto(
    @SerializedName("product_id")
    val productId: Long?,

    @SerializedName("media_url")
    val mediaUrl: String,

    @SerializedName("media_type")
    val mediaType: String
)