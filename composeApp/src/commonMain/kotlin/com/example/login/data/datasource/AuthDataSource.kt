package com.example.login.data.datasource

private data class LocalUser(val username: String, val password: String)

class AuthDataSource {

    private val users = listOf(
        LocalUser("admin", "1234"),
        LocalUser("mohan", "pass123"),
        LocalUser("test", "test@123")
    )

    fun login(username: String, password: String): Boolean {
        return users.any {
            it.username == username && it.password == password
        }
    }
}