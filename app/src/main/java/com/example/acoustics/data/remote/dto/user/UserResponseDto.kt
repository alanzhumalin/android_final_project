package com.example.acoustics.data.remote.dto.user

import com.google.gson.annotations.SerializedName

data class UserResponseDto(
    @SerializedName("id")
    val id: Long,

    @SerializedName("name")
    val name: String,

    @SerializedName("surname")
    val surname: String,

    @SerializedName("phone")
    val phone: String,

    @SerializedName("status")
    val status: String,

    @SerializedName("city")
    val city: CityResponseDto,

    @SerializedName("city_id")
    val cityId: Long,

    @SerializedName("role")
    val role: String,

    @SerializedName("most_watched_category")
    val mostWatchedCategory: Long?,

    @SerializedName("created_at")
    val createdAt: String
)
