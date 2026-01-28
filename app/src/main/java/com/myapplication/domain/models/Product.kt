package com.myapplication.domain.models

import com.myapplication.domain.models.ProductX

data class Product(
    val limit: Int,
    val products: List<ProductX>,
    val skip: Int,
    val total: Int
)