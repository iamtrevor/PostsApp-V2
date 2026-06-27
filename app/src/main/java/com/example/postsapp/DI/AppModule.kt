package com.example.postsapp.DI

import com.example.postsapp.Retrofit.ApiService
import com.example.postsapp.Retrofit.RetrofitInstance
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    //provides retrofit instance
    @Provides
    @Singleton
    fun provideRetrofitInstance() : RetrofitInstance {
        return RetrofitInstance()
    }

    //provide api service
    @Provides
    @Singleton
    fun provideApiService(retrofitInstance: RetrofitInstance) : ApiService {
        return retrofitInstance.api
    }

}


