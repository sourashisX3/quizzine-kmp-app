package com.qapp.quizzine.features.auth.presentation.viewmodels.intents

data class AuthenticationState(
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isUsernameDirty: Boolean = false,
    val isPasswordDirty: Boolean = false
)