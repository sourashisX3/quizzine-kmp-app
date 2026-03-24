package com.qapp.quizzine.features.onboarding.presentation.screens.desktop

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.qapp.quizzine.core.responsive.LocalWindowSizeClass
import com.qapp.quizzine.core.responsive.getAdaptivePadding
import com.qapp.quizzine.features.onboarding.presentation.screens.SplashScreenContent


// ==================== DESKTOP SPLASH SCREEN ====================
/**
 * Desktop Splash Screen Layout
 * - Full screen with primary color background
 * - Centered content with max width constraint
 * - Scale & fade animation
 */
@Composable
fun SplashScreenDesktop(navController: NavController?) {
    val windowSizeClass = LocalWindowSizeClass.current
    val padding = getAdaptivePadding(windowSizeClass)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary)
            .safeContentPadding()
            .padding(padding),
        contentAlignment = Center
    ) {
        SplashScreenContent(
            navController = navController,
            modifier = Modifier
                .padding(horizontal = 64.dp)
                .fillMaxSize(0.7f)
        )
    }
}
