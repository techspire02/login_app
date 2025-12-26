package com.example.login.domain.repository

import com.example.login.domain.model.User

interface AuthRepository {
    fun login(username: String, password: String): Result<User>
}