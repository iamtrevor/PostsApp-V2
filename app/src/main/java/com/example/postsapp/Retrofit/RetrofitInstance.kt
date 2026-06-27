package com.example.postsapp.Retrofit

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Singleton
class RetrofitInstance {

    private val BASE_URL = "https://jsonplaceholder.typicode.com/"

    //single api instance lazily initialized
    //will only be created the first time it is accessed
    val api : ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
        }
    }

