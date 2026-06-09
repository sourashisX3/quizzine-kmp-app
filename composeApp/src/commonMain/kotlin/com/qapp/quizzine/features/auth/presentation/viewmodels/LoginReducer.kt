package com.qapp.quizzine.features.auth.presentation.viewmodels

import com.qapp.quizzine.core.shared.utils.UiText
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.AuthenticationState

object LoginReducer {

    fun loading(current: AuthenticationState): AuthenticationState {
        return current.copy(isLoading = true, error = null)
    }

    fun success(current: AuthenticationState): AuthenticationState {
        return current.copy(isLoading = false, error = null)
    }

    fun error(current: AuthenticationState, error: UiText): AuthenticationState {
        return current.copy(isLoading = false, error = error)
    }
}
