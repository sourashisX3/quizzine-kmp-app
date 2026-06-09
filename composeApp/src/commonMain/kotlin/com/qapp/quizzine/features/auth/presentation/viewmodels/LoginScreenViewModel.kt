package com.qapp.quizzine.features.auth.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qapp.quizzine.core.config.network.models.Result
import com.qapp.quizzine.core.shared.utils.toUiText
import com.qapp.quizzine.features.auth.data.dto.LoginRequestModel
import com.qapp.quizzine.features.auth.domain.repository.AuthenticationRepository
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.AuthenticationEvent
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.AuthenticationState
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.LoginAction
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginScreenViewModel(
    private val authenticationRepository: AuthenticationRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(AuthenticationState())
    val state = _state
        .onStart { checkStoredSession() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            AuthenticationState()
        )

    private val _events = Channel<AuthenticationEvent>()
    val events = _events.receiveAsFlow()

    fun onAction(action: LoginAction) {
        when (action) {
            is LoginAction.OnUsernameChange -> {
                _state.update {
                    it.copy(
                        username = action.username,
                        isUsernameDirty = true
                    )
                }
            }

            is LoginAction.OnPasswordChange -> {
                _state.update {
                    it.copy(
                        password = action.password,
                        isPasswordDirty = true
                    )
                }
            }

            is LoginAction.Login -> {
                login()
            }

            is LoginAction.ForgotPassword -> {
                // TODO: Implement forgot password logic
            }

            is LoginAction.OnSignUpClick -> {
                _events.trySend(AuthenticationEvent.NavigateToSignUp)
            }

            is LoginAction.DismissError -> {
                _state.update { it.copy(error = null) }
            }
        }
    }

    private fun checkStoredSession() {
        // Placeholder: Will check for a persisted auth token and emit
        // AuthenticationEvent.NavigateToHome if a valid session exists.
        // Requires session storage (e.g., DataStore/Keychain) — not yet implemented.
    }

    private fun login() = viewModelScope.launch {
        _state.update { LoginReducer.loading(it) }

        try {
            val result = authenticationRepository.login(
                LoginRequestModel(
                    username = _state.value.username,
                    password = _state.value.password
                )
            )

            when (result) {
                is Result.Success -> {
                    _state.update { LoginReducer.success(it) }
                    _events.send(AuthenticationEvent.LoginSuccess)
                }
                is Result.Error -> {
                    val uiError = result.error.toUiText()
                    _state.update { LoginReducer.error(it, uiError) }
                    _events.send(AuthenticationEvent.Error(uiError))
                }
            }
        } finally {
            _state.update { it.copy(isLoading = false) }
        }
    }
}
