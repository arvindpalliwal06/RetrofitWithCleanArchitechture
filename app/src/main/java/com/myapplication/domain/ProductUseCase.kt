package com.myapplication.domain

class ProductUseCase(val repository: ProductRepository) {
    suspend fun getProducts() = repository.getProducts()
}