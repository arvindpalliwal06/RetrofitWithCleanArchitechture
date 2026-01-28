package com.myapplication.data.repository

import com.myapplication.data.mapper.toEntity
import com.myapplication.domain.models.Product
import com.myapplication.data.remote.ApiClient
import com.myapplication.domain.ProductRepository
import com.myapplication.utils.Constants
import retrofit2.Response

class ProductRepoImpl : ProductRepository {
    override suspend fun getProducts(): Product {
        val result = ApiClient.apiClient.getProduct()
        if(result.isSuccessful)
        {
            return result.body()?.toEntity() as Product
        }else
        throw Exception(Constants.ERROR_MESSAGE)
    }
}