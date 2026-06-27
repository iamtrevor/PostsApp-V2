package com.example.postsapp.View

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.postsapp.ViewModel.PostsViewModel

//hiltViewModel() ->
@Composable
fun PostScreen(postsViewModel: PostsViewModel = hiltViewModel()){

    val posts = postsViewModel.post.collectAsState().value

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(text = "Posts app \n Hilt + Retrofit + MVVM",
            modifier = Modifier.padding(top = 16.dp,
            start = 24.dp))

        LazyColumn(
            modifier = Modifier.padding(16.dp)
        ) {
            items(posts){ post ->
                PostCard(post = post)
            }
        }


    }


}

