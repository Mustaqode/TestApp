package com.example.sampleapp.domain.repositories

import com.example.sampleapp.domain.models.UserInfo

interface UserRepository {
    suspend fun getUsers() : List<UserInfo>

}