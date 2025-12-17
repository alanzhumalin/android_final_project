package com.example.acoustics.data.remote.dto.user

import com.google.gson.annotations.SerializedName

data class CityResponseDto(
    @SerializedName("id")
    val id: Long,

    @SerializedName("name")
    val name: String
)
