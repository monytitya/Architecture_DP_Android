package com.example.architecture_dependancy.domain.usecase

import com.example.architecture_dependancy.domain.repository.UserRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke(email: String, password: String) = repository.login(email, password)
}
