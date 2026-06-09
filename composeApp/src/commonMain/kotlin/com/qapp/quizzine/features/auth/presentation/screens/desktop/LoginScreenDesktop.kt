package com.qapp.quizzine.features.auth.presentation.screens.desktop

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.qapp.quizzine.core.responsive.LocalWindowSizeClass
import com.qapp.quizzine.core.responsive.getAdaptivePadding
import com.qapp.quizzine.core.theme.SemanticSpacing
import com.qapp.quizzine.features.auth.presentation.screens.LoginScreenContent
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.AuthenticationState
import com.qapp.quizzine.features.auth.presentation.viewmodels.intents.LoginAction

@Composable
fun LoginScreenDesktop(
    state: AuthenticationState,
    onAction: (LoginAction) -> Unit
) {
    val windowSizeClass = LocalWindowSizeClass.current
    val adaptivePadding = getAdaptivePadding(windowSizeClass)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeContentPadding()
            .padding(adaptivePadding),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.9f),
            horizontalArrangement = Arrangement.spacedBy(64.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left Panel - Branding/Decorative
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        // Placeholder for branding
                    }
                }
            }

            // Right Panel - Login Form
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .widthIn(max = 500.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(
                        horizontal = SemanticSpacing.horizontalScreenPadding,
                        vertical = SemanticSpacing.verticalScreenPadding
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                LoginScreenContent(
                    state = state,
                    onAction = onAction
                )
            }
        }
    }
}
