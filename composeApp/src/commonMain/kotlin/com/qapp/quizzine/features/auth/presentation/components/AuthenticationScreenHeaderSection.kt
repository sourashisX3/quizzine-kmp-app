package com.qapp.quizzine.features.auth.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.qapp.quizzine.core.shared.utils.UiText
import quizzine.composeapp.generated.resources.Res
import quizzine.composeapp.generated.resources.login_message
import quizzine.composeapp.generated.resources.welcome_message

@Composable
fun AuthenticationScreenHeaderSection(
    modifier: Modifier = Modifier,
    title: UiText = UiText.StringResourceId(Res.string.welcome_message),
    description: UiText = UiText.StringResourceId(Res.string.login_message)
) {

    Column(
        modifier = modifier
    ) {
        Text(
            text = title.asString(),
            style = androidx.compose.material3.MaterialTheme.typography.headlineMedium
        )
        Text(
            text = description.asString(),
            style = androidx.compose.material3.MaterialTheme.typography.bodyMedium
        )
    }

}