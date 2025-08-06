package com.example.product_viewer

import retrofit2.http.GET

interface ApiService{
    @GET("products")
    suspend fun getProducts():List<Product>
}