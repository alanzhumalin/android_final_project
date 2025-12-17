package com.example.acoustics.domain.usecase.request
import com.example.acoustics.domain.repository.RequestRepository
import javax.inject.Inject

class GetMyRequestsUseCase @Inject constructor(
    private val repo: RequestRepository
) {
    suspend operator fun invoke() = repo.getMyRequests()
}

