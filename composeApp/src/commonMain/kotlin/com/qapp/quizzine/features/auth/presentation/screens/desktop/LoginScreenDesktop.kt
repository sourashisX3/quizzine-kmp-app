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
import androidx.navigation.NavController
import com.qapp.quizzine.core.responsive.LocalWindowSizeClass
import com.qapp.quizzine.core.responsive.getAdaptivePadding
import com.qapp.quizzine.core.theme.SemanticSpacing
import com.qapp.quizzine.features.auth.presentation.intents.AuthenticationAction
import com.qapp.quizzine.features.auth.presentation.intents.AuthenticationState
import com.qapp.quizzine.features.auth.presentation.screens.LoginScreenContent

/**
 * Desktop Login Screen Layout
 *
 * Layout Details:
 * - Full screen with background color
 * - Two-column layout (optional visual panel + form)
 * - Centered form with max-width constraint (500dp)
 * - Adaptive padding based on window size class
 * - 90% of screen height for balanced appearance
 * - High-resolution optimizations
 * - Scroll support for content overflow
 *
 * Design Rationale:
 * - Desktop has maximum screen space for two-column layouts
 * - Left panel can display branding, illustrations, or decorative content
 * - Right panel contains the login form
 * - Maintains visual hierarchy and professional appearance
 * - Large padding for premium feel
 * - Centered content for better visual balance
 *
 * Future Enhancement:
 * - Left column can include animated illustrations or brand messaging
 * - Background image support for left panel
 * - Gradient overlays for visual interest
 */
@Composable
fun LoginScreenDesktop(
    navController: NavController? = null,
    onLoginAction: (AuthenticationAction) -> Unit,
    state: AuthenticationState,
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
            // Left Panel - Branding/Decorative (50% of available space)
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
                        // Placeholder for future illustrations or branding
                        // Can be replaced with:
                        // - Animated illustration
                        // - Brand logo and tagline
                        // - Background image
                        // - Promotional content
                    }
                }
            }

            // Right Panel - Login Form (50% of available space)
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
                    onLoginAction = onLoginAction,
                    state = state
                )
            }
        }
    }
}