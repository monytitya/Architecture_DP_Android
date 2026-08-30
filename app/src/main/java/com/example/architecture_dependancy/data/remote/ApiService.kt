package com.example.architecture_dependancy.data.remote

import com.example.architecture_dependancy.data.model.UserDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("users")
    suspend fun getUsers(@Query("page") page: Int = 1): ApiResponse
}

data class ApiResponse(
    val data: List<UserDto>
)
