package com.example.sampleapp

import com.example.sampleapp.domain.models.UserInfo
import com.example.sampleapp.domain.repositories.UserRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class MainViewModelTest {

    private val repository: UserRepository = FakeUserRepository()

    @Test
    fun getUsers_shouldReturnUserList() = runTest {

        val users = repository.getUsers()

        assertEquals(3, users.size)
        assertEquals("Mustaq", users[0].name)
    }
}

class FakeUserRepository : UserRepository {

    override suspend fun getUsers(): List<UserInfo> {

        delay(2000)

        return listOf(
            UserInfo(
                "Mustaq",
                "Aalandur"
            ),
            UserInfo(
                "Sameer",
                "Aalandur"
            ),
            UserInfo(
                "Saravanan",
                "Aalandur"
            )
        )
    }
}