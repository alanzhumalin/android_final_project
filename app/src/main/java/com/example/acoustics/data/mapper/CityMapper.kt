package com.example.acoustics.data.mapper

import com.example.acoustics.data.remote.dto.user.CityResponseDto
import com.example.acoustics.domain.model.City

fun CityResponseDto.toDomain(): City {
    return City(
        id = id,
        name = name
    )
}

