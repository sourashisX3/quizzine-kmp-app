package com.qapp.quizzine.features.auth.presentation.screens.tablet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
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
 * Tablet Login Screen Layout
 * 
 * Layout Details:
 * - Full screen with background color
 * - Centered content with max-width constraint (600dp)
 * - Adaptive padding based on window size class
 * - Vertical centering with scroll support
 * - 80% of screen height for better space utilization
 * - Optimized spacing for tablet devices
 * 
 * Design Rationale:
 * - Tablets have more horizontal space, so we constrain width
 * - Maintains visual balance and readability
 * - Content remains centered for better aesthetics
 * - Scroll support for small tablets and landscape mode
 * - Similar spacing to mobile but with adaptive adjustments
 */
@Composable
fun LoginScreenTablet(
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
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.85f)
                .widthIn(max = 600.dp)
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