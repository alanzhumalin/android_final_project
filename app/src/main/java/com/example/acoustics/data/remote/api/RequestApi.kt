package com.example.acoustics.data.remote.api

import com.example.acoustics.data.remote.dto.request.CreateRequestBodyDto
import com.example.acoustics.data.remote.dto.request.MyRequestDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.Response

interface RequestApi {
    @POST("request")
    suspend fun createRequest(@Body dto: CreateRequestBodyDto)

    @GET("request/my")
    suspend fun getMyRequests(): Response<List<MyRequestDto>>

}
