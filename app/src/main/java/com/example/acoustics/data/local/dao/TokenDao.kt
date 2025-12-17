package com.example.acoustics.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.acoustics.data.local.entity.TokenEntity

@Dao
interface TokenDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveTokens(token: TokenEntity)

    @Query("SELECT * FROM tokens WHERE id = 0 LIMIT 1")
    suspend fun getTokens(): TokenEntity?

    @Query("DELETE FROM tokens")
    suspend fun clearTokens()
}
