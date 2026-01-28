package com.myapplication.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

/*    val apiClient : ApiInterface by lazy {
        Retrofit.Builder().client(OkHttpClient.Builder().build())
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(ApiInterface::class.java)
    }*/
    val apiClient: ApiInterface by lazy {
        Retrofit.Builder()
            .client(OkHttpClient.Builder().addInterceptor(HttpLoggingInterceptor().apply {
                HttpLoggingInterceptor.Level.BODY
            }).build()).baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create()).build().create(ApiInterface::class.java)
    }
}
