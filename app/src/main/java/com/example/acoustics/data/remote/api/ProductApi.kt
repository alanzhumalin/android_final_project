package com.example.acoustics.data.remote.api

import com.example.acoustics.data.remote.dto.product.ProductDto
import com.example.acoustics.data.remote.dto.product.ProductListResponseDto
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductApi {

    @GET("product")
    suspend fun getProducts(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): ProductListResponseDto

    @GET("product/{id}")
    suspend fun getProductById(
        @Path("id") id: Long
    ): ProductDto

    @POST("product/view/{id}")
    suspend fun incrementView(
        @Path("id") id: Long
    )

    @GET("product/search")
    suspend fun searchProducts(
        @Query("brand_id") brandId: Int? = null,
        @Query("category_id") categoryId: Int? = null,
        @Query("name") name: String? = null,
        @Query("min_price") minPrice: Double? = null,
        @Query("max_price") maxPrice: Double? = null,
        @Query("sort_by") sortBy: String? = null,
        @Query("order") order: String? = null,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): ProductListResponseDto


}
