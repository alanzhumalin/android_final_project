package com.example.acoustics.data.repository

import com.example.acoustics.data.local.dao.TokenDao
import com.example.acoustics.data.remote.api.RequestApi
import com.example.acoustics.domain.repository.RequestRepository
import javax.inject.Inject
import com.example.acoustics.data.mapper.toDomain
import com.example.acoustics.data.remote.dto.request.CreateRequestBodyDto
import com.example.acoustics.data.remote.dto.request.RequestItemDto
import com.example.acoustics.domain.model.Request
import com.example.acoustics.domain.usecase.request.CreateRequestItem
import com.example.acoustics.utils.JwtUtils

class RequestRepositoryImpl @Inject constructor(
    private val requestApi: RequestApi,
    private val tokenDao: TokenDao
) : RequestRepository {

    override suspend fun createRequest(
        address: String,
        cityId: Long,
        comments: String,
        items: List<CreateRequestItem>
    ) {
        val total = items.sumOf { it.price * it.count }

        val accessToken = tokenDao.getTokens()?.accessToken
            ?: throw IllegalStateException("No access token")

        val userId = JwtUtils.getUserIdFromJwt(accessToken)
            ?: throw IllegalStateException("Cannot read user_id from token")

        requestApi.createRequest(
            CreateRequestBodyDto(
                address = address,
                cityId = cityId,
                comments = comments,
                items = items.map {
                    RequestItemDto(
                        count = it.count,
                        price = it.price,
                        productId = it.productId
                    )
                },
                total = total,
                userId = userId
            )
        )
    }

    override suspend fun getMyRequests(): List<Request> {
        val response = requestApi.getMyRequests()
        val data = response.body().orEmpty()
        return data.map { it.toDomain() }
    }

}
