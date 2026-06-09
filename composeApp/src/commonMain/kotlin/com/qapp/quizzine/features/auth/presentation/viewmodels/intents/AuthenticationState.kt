package com.qapp.quizzine.features.auth.presentation.viewmodels.intents

import com.qapp.quizzine.core.shared.utils.UiText

data class AuthenticationState(
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: UiText? = null,
    val isUsernameDirty: Boolean = false,
    val isPasswordDirty: Boolean = false
)