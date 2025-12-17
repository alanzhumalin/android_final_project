package com.example.acoustics.data.repository

import com.example.acoustics.data.local.dao.FavoriteDao
import com.example.acoustics.data.local.dao.TokenDao
import com.example.acoustics.data.local.dao.UserDao
import com.example.acoustics.data.local.entity.FavoriteProductEntity
import com.example.acoustics.domain.repository.LocalRepository
import javax.inject.Inject

class LocalRepositoryImpl @Inject constructor(
    private val userDao: UserDao,
    private val tokenDao: TokenDao,
    private val favoriteDao: FavoriteDao
) : LocalRepository {

    override suspend fun isLoggedIn(): Boolean {
        return tokenDao.getTokens() != null
    }

    override suspend fun clearAll() {
        tokenDao.clearTokens()
        userDao.clearUser()
    }

    override suspend fun addToFavorites(productId: Long) {
        favoriteDao.addToFavorites(
            FavoriteProductEntity(productId)
        )
    }

    override suspend fun removeFromFavorites(productId: Long) {
        favoriteDao.removeFromFavorites(productId)
    }

    override suspend fun getFavorites(): List<Long> {
        return favoriteDao.getFavorites().map { it.productId }
    }
}
