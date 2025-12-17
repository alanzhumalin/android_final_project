package com.example.acoustics.domain.usecase.request
import com.example.acoustics.domain.repository.RequestRepository
import javax.inject.Inject

class CreateRequestUseCase @Inject constructor(
    private val repository: RequestRepository
) {
    suspend operator fun invoke(
        address: String,
        cityId: Long,
        comments: String,
        items: List<CreateRequestItem>
    ) {
        repository.createRequest(address, cityId, comments, items)
    }
}

data class CreateRequestItem(
    val productId: Long,
    val count: Int,
    val price: Long
)