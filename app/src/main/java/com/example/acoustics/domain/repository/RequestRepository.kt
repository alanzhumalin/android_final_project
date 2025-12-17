package com.example.acoustics.domain.repository
import com.example.acoustics.domain.model.Request
import com.example.acoustics.domain.usecase.request.CreateRequestItem

interface RequestRepository {

    suspend fun createRequest(
        address: String,
        cityId: Long,
        comments: String,
        items: List<CreateRequestItem>
    )

    suspend fun getMyRequests(): List<Request>
}
