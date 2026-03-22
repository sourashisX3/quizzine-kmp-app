package com.qapp.quizzine.features.onboarding.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.qapp.quizzine.core.responsive.LocalWindowSizeClass
import com.qapp.quizzine.core.responsive.ScreenType
import com.qapp.quizzine.core.responsive.getAdaptivePadding
import com.qapp.quizzine.core.responsive.getAdaptiveGutterSpacing
import com.qapp.quizzine.features.onboarding.presentation.components.OnboardingHeader


@Preview(showBackground = true)
@Composable
fun OnboardingScreenRoot() {
    OnboardingScreen(navController = null)
}

/**
 * Main Onboarding Router
 * Routes to appropriate layout based on screen size
 */
@Composable
fun OnboardingScreen(navController: NavController? = null) {
    val windowSizeClass = LocalWindowSizeClass.current

    when (windowSizeClass.screenType) {
        ScreenType.MOBILE -> OnboardingScreenMobile(navController)
        ScreenType.MOBILE_LANDSCAPE -> OnboardingScreenMobile(navController)
        ScreenType.TABLET -> OnboardingScreenTablet(navController)
        ScreenType.DESKTOP -> OnboardingScreenDesktop(navController)
    }
}

// ==================== MOBILE LAYOUT ====================
/**
 * Mobile (Phone) Layout
 * Single column, full screen experience
 */
@Composable
private fun OnboardingScreenMobile(navController: NavController?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeContentPadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OnboardingContent(
            navController = navController,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// ==================== TABLET LAYOUT ====================
/**
 * Tablet Layout
 * Two-column or single column with adaptive padding
 */
@Composable
private fun OnboardingScreenTablet(navController: NavController?) {
    val windowSizeClass = LocalWindowSizeClass.current
    val padding = getAdaptivePadding(windowSizeClass)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeContentPadding()
            .padding(padding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OnboardingContent(
            navController = navController,
            modifier = Modifier.fillMaxWidth(0.8f)
        )
    }
}

// ==================== DESKTOP LAYOUT ====================
/**
 * Desktop Layout
 * Master-detail style with content centered
 */
@Composable
private fun OnboardingScreenDesktop(navController: NavController?) {
    val windowSizeClass = LocalWindowSizeClass.current
    val padding = getAdaptivePadding(windowSizeClass)
    val gutter = getAdaptiveGutterSpacing(windowSizeClass)

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeContentPadding()
            .padding(padding),
        horizontalArrangement = Arrangement.spacedBy(gutter),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left side - placeholder or additional content
        Box(modifier = Modifier.weight(1f)) {
            // Can add side panel here
        }

        // Right side - main content
        Box(modifier = Modifier.weight(1f)) {
            OnboardingContent(
                navController = navController,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

// ==================== SHARED CONTENT ====================
/**
 * Shared onboarding content
 * Used across all responsive layouts
 */
@Composable
private fun OnboardingContent(
    navController: NavController?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(
            16.dp
        )
    ) {

        OnboardingHeader(
            modifier = Modifier.fillMaxWidth(),
            title = "Quizzine",
            onSkipClick = {},
        )
        // TODO: Add onboarding content here
        // - Hero images
        // - Feature descriptions
        // - Call-to-action buttons
    }
}