package com.qapp.quizzine.features.auth.presentation.intents

import com.qapp.quizzine.features.auth.domain.models.ForgetPasswordRequestModel
import com.qapp.quizzine.features.auth.domain.models.LoginRequestModel
import com.qapp.quizzine.features.auth.domain.models.SignUpRequestModel

sealed interface AuthenticationAction {
    data class Login(val loginRequestModel: LoginRequestModel) : AuthenticationAction
    data class SignUp(val signUpRequestModel: SignUpRequestModel) :
        AuthenticationAction

    data class ForgotPassword(val forgetPasswordRequestModel: ForgetPasswordRequestModel) :
        AuthenticationAction
}