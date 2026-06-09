package com.qapp.quizzine.features.auth.presentation.screens.tablet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.qapp.quizzine.core.theme.SemanticSpacing
import com.qapp.quizzine.features.auth.presentation.screens.LoginScreenContent
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.AuthenticationState
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.LoginAction

@Composable
fun LoginScreenTablet(
    state: AuthenticationState,
    onAction: (LoginAction) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Left Side - Visual/Branding (Optional for Tablet)
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            // Add branding/illustration here
        }

        // Right Side - Form
        Column(
            modifier = Modifier
                .weight(1.2f)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(SemanticSpacing.horizontalScreenPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(modifier = Modifier.widthIn(max = 450.dp)) {
                LoginScreenContent(
                    state = state,
                    onAction = onAction
                )
            }
        }
    }
}
