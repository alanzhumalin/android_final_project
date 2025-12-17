package com.example.acoustics.domain.model
import com.google.gson.annotations.SerializedName

data class CategoryDto(
    val id: Int,
    val name: String,
    @SerializedName("image_url")
    val imageUrl: String?
)
