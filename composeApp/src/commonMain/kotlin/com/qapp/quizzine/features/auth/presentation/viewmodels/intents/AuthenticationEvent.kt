package com.qapp.quizzine.features.auth.presentation.viewmodels.intents

import com.qapp.quizzine.core.shared.utils.UiText

sealed interface AuthenticationEvent {
    data object LoginSuccess : AuthenticationEvent
    data object NavigateToSignUp : AuthenticationEvent
    data class Error(val error: UiText) : AuthenticationEvent
}
