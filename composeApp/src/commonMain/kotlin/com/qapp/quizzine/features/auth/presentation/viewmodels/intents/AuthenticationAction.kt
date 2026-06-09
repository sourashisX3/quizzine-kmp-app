package com.qapp.quizzine.features.auth.presentation.viewmodels.intents

import com.qapp.quizzine.features.auth.data.dto.ForgetPasswordRequestModel
import com.qapp.quizzine.features.auth.data.dto.SignUpRequestModel

interface AuthenticationAction

sealed interface LoginAction : AuthenticationAction {
    data object Login : LoginAction
    data class OnUsernameChange(val username: String) : LoginAction
    data class OnPasswordChange(val password: String) : LoginAction
    data class ForgotPassword(val forgetPasswordRequestModel: ForgetPasswordRequestModel) : LoginAction
    data object OnSignUpClick : LoginAction
    data object DismissError : LoginAction
}

sealed interface SignUpAction : AuthenticationAction {
    data class SignUp(val signUpRequestModel: SignUpRequestModel) : SignUpAction
}
