package com.qapp.quizzine.features.auth.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.qapp.quizzine.core.config.navigation.Route
import com.qapp.quizzine.core.responsive.LocalWindowSizeClass
import com.qapp.quizzine.core.responsive.ScreenType
import com.qapp.quizzine.core.shared.components.button.AppButton
import com.qapp.quizzine.core.shared.components.text_field.AppPasswordTextField
import com.qapp.quizzine.core.shared.components.text_field.AppTextField
import com.qapp.quizzine.core.shared.components.text_field.InputValidators
import com.qapp.quizzine.core.shared.components.text_field.TextFieldHeight
import com.qapp.quizzine.core.shared.components.text_field.TextFieldVariant
import com.qapp.quizzine.core.shared.utils.UiText
import com.qapp.quizzine.core.theme.Spacing
import com.qapp.quizzine.features.auth.data.dto.ForgetPasswordRequestModel
import com.qapp.quizzine.features.auth.presentation.components.AuthenticationHeaderSection
import com.qapp.quizzine.features.auth.presentation.components.TextAndTextButton
import com.qapp.quizzine.features.auth.presentation.screens.desktop.LoginScreenDesktop
import com.qapp.quizzine.features.auth.presentation.screens.mobile.LoginScreenMobile
import com.qapp.quizzine.features.auth.presentation.screens.tablet.LoginScreenTablet
import com.qapp.quizzine.features.auth.presentation.viewmodels.LoginScreenViewModel
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.AuthenticationEvent
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.AuthenticationState
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.LoginAction
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import quizzine.composeapp.generated.resources.Res
import quizzine.composeapp.generated.resources.dont_have_account
import quizzine.composeapp.generated.resources.enter_password
import quizzine.composeapp.generated.resources.enter_username
import quizzine.composeapp.generated.resources.eye_closed_ic
import quizzine.composeapp.generated.resources.eye_ic
import quizzine.composeapp.generated.resources.forgot_password
import quizzine.composeapp.generated.resources.lock_ic
import quizzine.composeapp.generated.resources.login
import quizzine.composeapp.generated.resources.password
import quizzine.composeapp.generated.resources.signup
import quizzine.composeapp.generated.resources.user_ic
import quizzine.composeapp.generated.resources.username

@Composable
fun LoginScreenRoot(
    navController: NavController,
    viewModel: LoginScreenViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel.events) {
        viewModel.events.collect { event: AuthenticationEvent ->
            when (event) {
                is AuthenticationEvent.LoginSuccess -> {
                    navController.navigate(Route.HomeRoute) {
                        popUpTo(Route.LoginRoute) { inclusive = true }
                    }
                }
                is AuthenticationEvent.Error -> {
                    // Handled via state.error
                }
            }
        }
    }

    LoginScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is LoginAction.OnSignUpClick -> {
                    navController.navigate(Route.RegisterRoute)
                }
                else -> {
                    // All other actions (Login, Field changes) go to ViewModel
                    viewModel.onAction(action)
                }
            }
        }
    )
}

@Composable
fun LoginScreen(
    state: AuthenticationState,
    onAction: (LoginAction) -> Unit,
) {
    val windowSizeClass = LocalWindowSizeClass.current

    when (windowSizeClass.screenType) {
        ScreenType.MOBILE, ScreenType.MOBILE_LANDSCAPE -> LoginScreenMobile(
            state = state,
            onAction = onAction
        )

        ScreenType.TABLET -> LoginScreenTablet(
            state = state,
            onAction = onAction
        )

        ScreenType.DESKTOP -> LoginScreenDesktop(
            state = state,
            onAction = onAction
        )
    }
}

@Composable
fun LoginScreenContent(
    state: AuthenticationState,
    onAction: (LoginAction) -> Unit
) {
    var showPassword by remember { mutableStateOf(false) }
    var usernameValid by remember { mutableStateOf(true) }
    var passwordValid by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AuthenticationHeaderSection(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = Spacing.xxl)
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.xl),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AppTextField(
                value = state.username,
                onValueChange = { onAction(LoginAction.OnUsernameChange(it)) },
                label = UiText.StringResourceId(Res.string.username).asString(),
                placeholder = UiText.StringResourceId(Res.string.enter_username).asString(),
                variant = TextFieldVariant.OUTLINED,
                height = TextFieldHeight.REGULAR,
                isError = state.isUsernameDirty && InputValidators.username(state.username) != null,
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        painter = painterResource(Res.drawable.user_ic),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                validator = InputValidators::username,
                onValidationChange = { usernameValid = it }
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(Spacing.lg)
            ) {
                AppPasswordTextField(
                    value = state.password,
                    onValueChange = { onAction(LoginAction.OnPasswordChange(it)) },
                    label = UiText.StringResourceId(Res.string.password).asString(),
                    placeholder = UiText.StringResourceId(Res.string.enter_password).asString(),
                    variant = TextFieldVariant.OUTLINED,
                    height = TextFieldHeight.REGULAR,
                    isError = state.isPasswordDirty && InputValidators.password(state.password) != null,
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            painter = painterResource(Res.drawable.lock_ic),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    showPassword = showPassword,
                    trailingIcon = {
                        IconButton(onClick = { showPassword = !showPassword }) {
                            Icon(
                                painter = painterResource(
                                    if (showPassword) Res.drawable.eye_ic else Res.drawable.eye_closed_ic
                                ),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    validator = InputValidators::password,
                    onValidationChange = { passwordValid = it }
                )

                Text(
                    text = UiText.StringResourceId(Res.string.forgot_password).asString(),
                    modifier = Modifier
                        .align(Alignment.End)
                        .clickable {
                            onAction(
                                LoginAction.ForgotPassword(
                                    ForgetPasswordRequestModel(email = state.username)
                                )
                            )
                        },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }

        Spacer(modifier = Modifier.height(Spacing.xxl))

        AppButton(
            modifier = Modifier.fillMaxWidth(),
            text = UiText.StringResourceId(Res.string.login),
            isLoading = state.isLoading,
            enabled = usernameValid && passwordValid && state.username.isNotEmpty() && state.password.isNotEmpty() && !state.isLoading,
            onClick = { onAction(LoginAction.Login) }
        )

        state.error?.let {
            Snackbar(
                modifier = Modifier.padding(Spacing.lg),
                action = {
                    Text(
                        text = "OK",
                        modifier = Modifier.clickable { /* Dismiss Logic */ },
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            ) {
                Text(text = it)
            }
        }

        Spacer(modifier = Modifier.height(Spacing.xl))

        TextAndTextButton(
            text = UiText.StringResourceId(Res.string.dont_have_account).asString(),
            buttonText = UiText.StringResourceId(Res.string.signup).asString(),
            onButtonClick = { onAction(LoginAction.OnSignUpClick) }
        )
    }
}
