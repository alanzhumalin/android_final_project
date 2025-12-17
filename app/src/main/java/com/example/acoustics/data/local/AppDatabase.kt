package com.example.acoustics.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.acoustics.data.local.dao.FavoriteDao
import com.example.acoustics.data.local.dao.TokenDao
import com.example.acoustics.data.local.dao.UserDao
import com.example.acoustics.data.local.entity.FavoriteProductEntity
import com.example.acoustics.data.local.entity.TokenEntity
import com.example.acoustics.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        TokenEntity::class,
        FavoriteProductEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun tokenDao(): TokenDao
    abstract fun favoriteDao(): FavoriteDao
}
