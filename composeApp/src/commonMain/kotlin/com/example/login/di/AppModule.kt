package com.example.login.di

import com.example.login.data.datasource.AuthDataSource
import com.example.login.data.repository.AuthRepositoryImpl
import com.example.login.domain.usecase.LoginUseCase
import com.example.login.presentation.LoginViewModel

object AppModule {

    private val authDataSource = AuthDataSource()
    private val authRepository = AuthRepositoryImpl(authDataSource)
    private val loginUseCase = LoginUseCase(authRepository)

    fun provideLoginViewModel(): LoginViewModel {
        return LoginViewModel(loginUseCase)
    }
}