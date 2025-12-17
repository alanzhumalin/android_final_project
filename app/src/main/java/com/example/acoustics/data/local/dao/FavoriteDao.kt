package com.example.acoustics.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.acoustics.data.local.entity.FavoriteProductEntity

@Dao
interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToFavorites(product: FavoriteProductEntity)

    @Query("DELETE FROM favorite_products")
    suspend fun clearFavorites()

    @Query("DELETE FROM favorite_products WHERE productId = :productId")
    suspend fun removeFromFavorites(productId: Long)

    @Query("SELECT * FROM favorite_products")
    suspend fun getFavorites(): List<FavoriteProductEntity>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_products WHERE productId = :productId)")
    suspend fun isFavorite(productId: Long): Boolean
}
