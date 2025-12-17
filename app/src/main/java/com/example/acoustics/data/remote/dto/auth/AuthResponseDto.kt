package com.example.acoustics.data.remote.dto.auth

import com.example.acoustics.data.remote.dto.user.UserResponseDto
import com.google.gson.annotations.SerializedName

data class AuthResponseDto(
    @SerializedName("user")
    val user: UserResponseDto,

    @SerializedName("token")
    val token: TokenPairDto
)
