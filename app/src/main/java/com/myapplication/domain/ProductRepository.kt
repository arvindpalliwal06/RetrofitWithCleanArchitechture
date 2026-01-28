package com.myapplication.domain

import com.myapplication.domain.models.Product
import retrofit2.Response

interface ProductRepository {

    suspend fun getProducts(): Product
}