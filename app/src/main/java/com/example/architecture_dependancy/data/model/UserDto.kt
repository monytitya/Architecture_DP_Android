package com.example.architecture_dependancy.data.model

import com.example.architecture_dependancy.domain.model.User

data class UserDto(
    val id: Int,
    val first_name: String,
    val last_name: String,
    val email: String,
    val avatar: String
) {
    fun toDomain() = User(
        id = id,
        name = "$first_name $last_name",
        email = email,
        avatar = avatar
    )
}
