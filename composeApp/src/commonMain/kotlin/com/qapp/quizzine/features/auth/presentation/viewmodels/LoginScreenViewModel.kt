package com.qapp.quizzine.features.auth.presentation.viewmodels

import androidx.lifecycle.ViewModel
import com.qapp.quizzine.features.auth.domain.repository.AuthenticationRepository

class LoginScreenViewModel(
    private val authenticationRepository: AuthenticationRepository
) : ViewModel() {

}