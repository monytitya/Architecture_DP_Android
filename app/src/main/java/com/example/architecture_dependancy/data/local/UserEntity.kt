package com.example.architecture_dependancy.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.architecture_dependancy.domain.model.User

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val email: String,
    val avatar: String
) {
    fun toDomain() = User(id, name, email, avatar)
}

fun User.toEntity() = UserEntity(id, name, email, avatar)
