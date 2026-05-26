package com.example.sampleapp.data.repositories

import com.example.sampleapp.data.datasources.remote.ApiService
import com.example.sampleapp.domain.models.UserInfo
import com.example.sampleapp.domain.repositories.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    val apiService: ApiService
) : UserRepository {

    override suspend fun getUsers(): List<UserInfo> {
        return apiService.getUsers().map { user ->
            UserInfo(
                name = user.name,
                street = user.address.street
            )
        }
    }
}