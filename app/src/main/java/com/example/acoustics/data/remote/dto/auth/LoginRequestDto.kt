package com.example.acoustics.data.remote.dto.auth

import com.google.gson.annotations.SerializedName

data class LoginRequestDto(
    @SerializedName("phone")
    val phone: String,

    @SerializedName("password")
    val password: String
)
