package com.example.sampleapp.di

import com.example.sampleapp.data.datasources.remote.ApiService
import com.example.sampleapp.data.repositories.UserRepositoryImpl
import com.example.sampleapp.domain.repositories.UserRepository
import com.google.gson.Gson
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofit() =
        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com")
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()

    @Provides
    @Singleton
    fun provideService(retrofit: Retrofit) = retrofit.create<ApiService>(ApiService::class.java)


    @Provides
    fun providesUserRepository(apiService: ApiService): UserRepository =
        UserRepositoryImpl(apiService = apiService)

}