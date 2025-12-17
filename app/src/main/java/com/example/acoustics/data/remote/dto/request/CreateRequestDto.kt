package com.example.acoustics.data.remote.dto.request

import com.google.gson.annotations.SerializedName

data class CreateRequestBodyDto(
    @SerializedName("address") val address: String,
    @SerializedName("city_id") val cityId: Long,
    @SerializedName("comments") val comments: String,
    @SerializedName("items") val items: List<RequestItemDto>,
    @SerializedName("total") val total: Long,
    @SerializedName("user_id") val userId: Long? = null
)

data class RequestItemDto(
    @SerializedName("count") val count: Int,
    @SerializedName("price") val price: Long,
    @SerializedName("product_id") val productId: Long
)