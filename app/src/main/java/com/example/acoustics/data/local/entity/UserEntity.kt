package com.example.acoustics.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: Long,

    val name: String,
    val surname: String,
    val phone: String,
    val status: String,
    val cityId: Long,
    val role: String,
    val mostWatchedCategory: Long?,
    val createdAt: String
)
