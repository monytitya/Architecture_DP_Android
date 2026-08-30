package com.example.architecture_dependancy.data.repository

import com.example.architecture_dependancy.data.local.UserDao
import com.example.architecture_dependancy.data.local.toEntity
import com.example.architecture_dependancy.data.remote.ApiService
import com.example.architecture_dependancy.domain.model.User
import com.example.architecture_dependancy.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val userDao: UserDao
) : UserRepository {

    override fun getUsers(): Flow<List<User>> {
        return userDao.getUsers().map { entities ->
            entities.map { it.toDomain() }
        }.onEach {
            if (it.isEmpty()) {
                refreshUsers()
            }
        }
    }

    private suspend fun refreshUsers() {
        val response = apiService.getUsers()
        val users = response.data.map { it.toDomain() }
        userDao.insertUsers(users.map { it.toEntity() })
    }

    override suspend fun login(email: String, password: String): User {
        // Mock login
        return User(1, "Test User", email, "")
    }
}
