package com.myapplication.data.mapper

import com.myapplication.data.model.ProductDTO
import com.myapplication.domain.models.Product

fun ProductDTO.toEntity(): Product
{
    return Product(limit = limit ,products = products , skip = skip ,total = total )
}