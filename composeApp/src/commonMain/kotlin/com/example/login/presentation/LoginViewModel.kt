package com.example.login.presentation

import com.example.login.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class LoginViewModel(
    private val loginUseCase: LoginUseCase
) {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state

    fun onIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.Submit -> login(intent.username, intent.password)
        }
    }

    private fun login(username: String, password: String) {
        _state.value = _state.value.copy(isLoading = true, error = null)

        val result = loginUseCase.execute(username, password)

        _state.value = result.fold(
            onSuccess = {
                LoginState(isLoggedIn = true)
            },
            onFailure = {
                LoginState(error = it.message)
            }
        )
    }
}