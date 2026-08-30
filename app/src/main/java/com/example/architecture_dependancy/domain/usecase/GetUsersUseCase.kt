package com.example.architecture_dependancy.domain.usecase

import com.example.architecture_dependancy.domain.repository.UserRepository
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {
    operator fun invoke() = repository.getUsers()
}
