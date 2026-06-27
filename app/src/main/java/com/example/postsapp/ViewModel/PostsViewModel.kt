package com.example.postsapp.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postsapp.Repository.PostsRepository
import com.example.postsapp.Retrofit.Post
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel //tells hilt to manage di for this viewModel
class PostsViewModel @Inject constructor(private val postsRepository: PostsRepository) : ViewModel(){

   private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val post : StateFlow<List<Post>> get() = _posts
     //get() ->read only public version of posts

    init {
        fetchPosts()
    }

    fun fetchPosts(){
        viewModelScope.launch {
            val posts = postsRepository.getPosts()
            _posts.value = posts
        }
    }



}


