package com.example.acoustics.data.remote.dto.auth

import com.google.gson.annotations.SerializedName

data class RefreshRequestDto(
    @SerializedName("refresh_token")
    val refreshToken: String
)