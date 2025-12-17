package com.example.acoustics.domain.model
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Product(
    val id: Long,
    val name: String,
    val price: Double,
    val description: String,
    val brand: String,
    val brandImage: String,
    val category: String,
    val categoryImage: String,
    val views: Int,
    val photoImage: String
) : Parcelable
