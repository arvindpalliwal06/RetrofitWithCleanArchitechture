package com.myapplication.data.remote

import com.myapplication.data.model.ProductDTO
import com.myapplication.domain.models.Product
import retrofit2.Response
import retrofit2.http.GET

interface ApiInterface {

    @GET("products")
    suspend fun getProduct(): Response<ProductDTO>
}