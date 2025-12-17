package com.example.acoustics.presentation.request.my_requests
import com.example.acoustics.domain.model.Request

data class RequestsState(
    val isLoading: Boolean = false,
    val requests: List<Request> = emptyList(),
    val error: String? = null
)
