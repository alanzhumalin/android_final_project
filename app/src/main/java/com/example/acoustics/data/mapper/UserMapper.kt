package com.example.acoustics.data.mapper

import com.example.acoustics.data.remote.dto.user.UserResponseDto
import com.example.acoustics.domain.model.User

fun UserResponseDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        surname = surname,
        phone = phone,
        role = role,
        city = city.toDomain()
    )
}
