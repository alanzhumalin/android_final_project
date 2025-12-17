package com.example.acoustics.data.repository

import com.example.acoustics.data.local.dao.FavoriteDao
import com.example.acoustics.data.local.dao.TokenDao
import com.example.acoustics.data.local.dao.UserDao
import com.example.acoustics.data.local.entity.TokenEntity
import com.example.acoustics.data.remote.api.AuthApi
import com.example.acoustics.data.remote.dto.auth.LoginRequestDto
import com.example.acoustics.data.remote.dto.auth.RefreshRequestDto
import com.example.acoustics.data.remote.dto.auth.RegisterRequestDto
import com.example.acoustics.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
    private val userDao: UserDao,
    private val tokenDao: TokenDao,
    private val favoriteDao: FavoriteDao
) : AuthRepository {

    override suspend fun login(phone: String, password: String) {
        val tokens = authApi.login(LoginRequestDto(phone, password))

        tokenDao.saveTokens(
            TokenEntity(
                accessToken = tokens.accessToken,
                refreshToken = tokens.refreshToken
            )
        )
  }

    override suspend fun register(
        name: String,
        surname: String,
        phone: String,
        password: String,
        cityId: Int
    ) {
        val tokens = authApi.register(
            RegisterRequestDto(
                name = name,
                surname = surname,
                phone = phone,
                password = password,
                cityId = cityId
            )
        )

        tokenDao.saveTokens(
            TokenEntity(
                accessToken = tokens.accessToken,
                refreshToken = tokens.refreshToken
            )
        )
    }


    override suspend fun refreshToken(refreshToken: String) {
        val tokens = authApi.refresh(RefreshRequestDto(refreshToken))

        tokenDao.saveTokens(
            TokenEntity(
                accessToken = tokens.accessToken,
                refreshToken = tokens.refreshToken
            )
        )
    }


    override suspend fun logout() {
        tokenDao.clearTokens()
        userDao.clearUser()
        favoriteDao.clearFavorites()
    }
}
