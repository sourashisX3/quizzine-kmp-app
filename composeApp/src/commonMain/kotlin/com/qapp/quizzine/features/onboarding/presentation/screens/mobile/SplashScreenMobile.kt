package com.qapp.quizzine.features.onboarding.presentation.screens.mobile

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
import com.qapp.quizzine.features.onboarding.presentation.screens.SplashScreenContent

// ==================== MOBILE SPLASH SCREEN ====================
/**
 * Mobile Splash Screen Layout
 * - Full screen with primary color background
 * - Centered title and description
 * - Scale & fade animation
 */
@Composable
fun SplashScreenMobile(navController: NavController?) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary)
            .safeContentPadding(),
        contentAlignment = Center
    ) {
        SplashScreenContent(
            navController = navController,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
    }
}