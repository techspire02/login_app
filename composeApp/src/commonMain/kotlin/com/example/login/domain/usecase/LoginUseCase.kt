package com.example.login.domain.usecase

import com.example.login.domain.model.User
import com.example.login.domain.repository.AuthRepository

class LoginUseCase(
    private val repository: AuthRepository
) {
    fun execute(username: String, password: String): Result<User> {
        return repository.login(username, password)
    }
}