package com.example.login.data.repository

import com.example.login.data.datasource.AuthDataSource
import com.example.login.domain.model.User
import com.example.login.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val dataSource: AuthDataSource
) : AuthRepository {

    override fun login(username: String, password: String): Result<User> {
        return if (dataSource.login(username, password)) {
            Result.success(
                User(
                    id = "1",
                    username = username
                )
            )
        } else {
            Result.failure(Exception("Invalid username or password"))
        }
    }
}