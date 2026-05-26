package com.example.sampleapp.data.datasources.remote

import com.example.sampleapp.data.models.User
import retrofit2.http.GET

interface ApiService {

    @GET("/users")
    suspend fun getUsers() : List<User>

}