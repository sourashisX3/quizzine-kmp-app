package com.qapp.quizzine.features.auth.presentation.screens.mobile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.qapp.quizzine.core.responsive.LocalWindowSizeClass
import com.qapp.quizzine.core.responsive.ScreenType
import com.qapp.quizzine.core.theme.SemanticSpacing
import com.qapp.quizzine.features.auth.presentation.intents.AuthenticationAction
import com.qapp.quizzine.features.auth.presentation.intents.AuthenticationState
import com.qapp.quizzine.features.auth.presentation.screens.LoginScreenContent

/**
 * Mobile Login Screen Layout
 *
 * Layout Details:
 * - Full screen height with background color
 * - Single column, top-to-bottom arrangement
 * - Safe area padding (notches, bottom navigation)
 * - Horizontal padding for screen edges
 * - Vertical scroll support for small devices
 * - Centered content alignment
 * - Optimized spacing for mobile devices
 */
@Composable
fun LoginScreenMobile(
    navController: NavController? = null,
    onLoginAction: (AuthenticationAction) -> Unit,
    state: AuthenticationState,
) {
    val windowSizeClass = LocalWindowSizeClass.current
    val isLandscape = windowSizeClass.screenType == ScreenType.MOBILE_LANDSCAPE

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
            .safeContentPadding()
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = SemanticSpacing.horizontalScreenPadding,
                vertical = if (isLandscape) 8.dp else SemanticSpacing.verticalScreenPadding
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = if (isLandscape) Arrangement.Center else Arrangement.SpaceBetween
    ) {
        // Content wrapper with padding for landscape mode
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (isLandscape) Modifier else Modifier.weight(1f)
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