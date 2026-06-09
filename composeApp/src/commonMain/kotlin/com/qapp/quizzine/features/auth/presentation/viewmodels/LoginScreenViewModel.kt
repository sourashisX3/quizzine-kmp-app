package com.qapp.quizzine.features.auth.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qapp.quizzine.core.config.network.models.onError
import com.qapp.quizzine.core.config.network.models.onSuccess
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
        .onStart {
            // Initial logic if needed

        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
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
                // Handled by UI navigation in LoginScreenRoot
            }
        }
    }

    private fun login() = viewModelScope.launch {
        _state.update { it.copy(isLoading = true, error = null) }

        val result = authenticationRepository.login(
            LoginRequestModel(
                username = _state.value.username,
                password = _state.value.password
            )
        )

        result
            .onSuccess { _ ->
                _state.update { it.copy(isLoading = false) }
                _events.send(AuthenticationEvent.LoginSuccess)
            }
            .onError { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = error.toString()
                    )
                }
            }
    }
}
