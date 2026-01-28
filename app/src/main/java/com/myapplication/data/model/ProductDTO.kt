package com.myapplication.data.model

import com.myapplication.domain.models.ProductX

data class ProductDTO(
    val limit: Int,
    val products: List<ProductX>,
    val skip: Int,
    val total: Int
)