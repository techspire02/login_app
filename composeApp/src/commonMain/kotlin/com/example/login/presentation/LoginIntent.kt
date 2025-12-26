package com.example.login.presentation

sealed class LoginIntent {
    data class Submit(val username: String, val password: String) : LoginIntent()
}