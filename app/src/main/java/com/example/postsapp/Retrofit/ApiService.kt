package com.example.postsapp.Retrofit

import retrofit2.http.GET

//define the structure of http api calls
interface ApiService {

    @GET("posts")
    suspend fun getPosts() : List<Post>

}