package com.example.postsapp.Repository

import com.example.postsapp.Retrofit.ApiService
import com.example.postsapp.Retrofit.Post
import javax.inject.Inject

class PostsRepository @Inject constructor(private val apiService: ApiService){

    suspend fun getPosts() : List<Post> {
        return apiService.getPosts()
    }
}

