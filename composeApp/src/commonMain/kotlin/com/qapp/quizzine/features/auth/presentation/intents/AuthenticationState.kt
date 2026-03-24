package com.qapp.quizzine.features.auth.presentation.intents

data class AuthenticationState(
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)