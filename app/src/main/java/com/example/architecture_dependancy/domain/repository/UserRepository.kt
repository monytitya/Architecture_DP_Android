package com.example.architecture_dependancy.domain.repository

import com.example.architecture_dependancy.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<List<User>>
    suspend fun login(email: String, password: String): User
}
