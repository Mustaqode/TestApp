package com.example.sampleapp.domain.usecases

import com.example.sampleapp.domain.models.UserInfo
import com.example.sampleapp.domain.repositories.UserRepository
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    val repository: UserRepository
) {

    suspend fun get() : List<UserInfo> =
        repository.getUsers()

}