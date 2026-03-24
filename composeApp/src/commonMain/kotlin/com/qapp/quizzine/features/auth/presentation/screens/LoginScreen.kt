package com.qapp.quizzine.features.auth.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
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
import com.qapp.quizzine.features.auth.domain.models.ForgetPasswordRequestModel
import com.qapp.quizzine.features.auth.domain.models.LoginRequestModel
import com.qapp.quizzine.features.auth.presentation.components.AuthenticationScreenHeaderSection
import com.qapp.quizzine.features.auth.presentation.intents.AuthenticationAction
import com.qapp.quizzine.features.auth.presentation.intents.AuthenticationState
import com.qapp.quizzine.features.auth.presentation.screens.desktop.LoginScreenDesktop
import com.qapp.quizzine.features.auth.presentation.screens.mobile.LoginScreenMobile
import com.qapp.quizzine.features.auth.presentation.screens.tablet.LoginScreenTablet
import com.qapp.quizzine.features.auth.presentation.viewmodels.LoginScreenViewModel
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import quizzine.composeapp.generated.resources.Res
import quizzine.composeapp.generated.resources.enter_password
import quizzine.composeapp.generated.resources.enter_username
import quizzine.composeapp.generated.resources.eye_closed_ic
import quizzine.composeapp.generated.resources.eye_ic
import quizzine.composeapp.generated.resources.forgot_password
import quizzine.composeapp.generated.resources.lock_ic
import quizzine.composeapp.generated.resources.login
import quizzine.composeapp.generated.resources.password
import quizzine.composeapp.generated.resources.user_ic
import quizzine.composeapp.generated.resources.username


@Preview(showBackground = true)
@Composable
fun LoginScreenRoot(
    viewModel: LoginScreenViewModel = koinViewModel<LoginScreenViewModel>(),
) {
    LoginScreen()
}

@Composable
fun LoginScreen(
    navController: NavController? = null
) {
    val windowSizeClass = LocalWindowSizeClass.current

    when (windowSizeClass.screenType) {
        ScreenType.MOBILE -> LoginScreenMobile(
            navController,
            state = AuthenticationState(),
            onLoginAction = { /* No-op for preview */ })

        ScreenType.MOBILE_LANDSCAPE -> LoginScreenMobile(
            navController,
            state = AuthenticationState(),
            onLoginAction = { /* No-op for preview */ })

        ScreenType.TABLET -> LoginScreenTablet(
            navController,
            state = AuthenticationState(),
            onLoginAction = { /* No-op for preview */ })

        ScreenType.DESKTOP -> LoginScreenDesktop(
            navController,
            state = AuthenticationState(),
            onLoginAction = { /* No-op for preview */ })
    }
}

/**
 * Login Screen Content Component
 *
 * Shared form component for all responsive layouts (mobile, tablet, desktop)
 * Handles all user input and form validation
 *
 * Features:
 * - Username input with validation
 * - Password input with show/hide toggle
 * - Forgot password link
 * - Login button with state-based enabling
 * - Consistent styling across all layouts
 * - Accessibility support
 */
@Composable
fun LoginScreenContent(
    state: AuthenticationState,
    onLoginAction: (AuthenticationAction) -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var usernameValid by remember { mutableStateOf(true) }
    var passwordValid by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Header section - Welcome & Description
        AuthenticationScreenHeaderSection(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = Spacing.xxl)
        )

        // Form section - Input fields
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.xl),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Username input field
            AppTextField(
                value = username,
                onValueChange = { newValue -> username = newValue },
                label = UiText.StringResourceId(Res.string.username).asString(),
                placeholder = UiText.StringResourceId(Res.string.enter_username).asString(),
                variant = TextFieldVariant.OUTLINED,
                height = TextFieldHeight.REGULAR,
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        painter = painterResource(Res.drawable.user_ic),
                        contentDescription = "User Icon",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                validator = InputValidators::username,
                onValidationChange = { isValid -> usernameValid = isValid }
            )

            // Password section with forgot password link
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(Spacing.lg)
            ) {
                // Password input field
                AppPasswordTextField(
                    value = password,
                    onValueChange = { newValue -> password = newValue },
                    label = UiText.StringResourceId(Res.string.password).asString(),
                    placeholder = UiText.StringResourceId(Res.string.enter_password).asString(),
                    variant = TextFieldVariant.OUTLINED,
                    height = TextFieldHeight.REGULAR,
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(
                            painter = painterResource(Res.drawable.lock_ic),
                            contentDescription = "Password Icon",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    showPassword = showPassword,
                    trailingIcon = {
                        IconButton(
                            onClick = { showPassword = !showPassword }
                        ) {
                            Icon(
                                painter = if (showPassword)
                                    painterResource(Res.drawable.eye_ic)
                                else
                                    painterResource(Res.drawable.eye_closed_ic),
                                contentDescription = if (showPassword)
                                    "Hide Password Icon"
                                else
                                    "Show Password Icon",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    validator = InputValidators::password,
                    onValidationChange = { isValid -> passwordValid = isValid }
                )

                // Forgot Password Link
                Text(
                    text = UiText.StringResourceId(Res.string.forgot_password).asString(),
                    modifier = Modifier
                        .align(Alignment.End)
                        .clickable(onClick = {
                            onLoginAction(
                                AuthenticationAction.ForgotPassword(
                                    ForgetPasswordRequestModel(
                                        email = username
                                    )
                                )
                            )
                        }),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }

        // Bottom section - Login button
        Spacer(modifier = Modifier.height(Spacing.xxl))

        AppButton(
            modifier = Modifier.fillMaxWidth(),
            text = UiText.StringResourceId(Res.string.login),
            enabled = usernameValid && passwordValid && username.isNotEmpty() && password.isNotEmpty(),
            onClick = {
                onLoginAction(
                    AuthenticationAction.Login(
                        LoginRequestModel(
                            username = username,
                            password = password
                        )
                    )
                )
            }
        )
    }
}