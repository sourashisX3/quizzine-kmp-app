package com.qapp.quizzine.features.onboarding.presentation.screens.desktop

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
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
import com.qapp.quizzine.core.responsive.getAdaptivePadding
import com.qapp.quizzine.core.theme.SemanticSpacing
import com.qapp.quizzine.features.onboarding.presentation.screens.OnboardingScreenContent

// ==================== DESKTOP ONBOARDING SCREEN ====================
/**
 * Desktop Onboarding Screen Layout
 * - Full screen with background color
 * - Centered content with max-width constraint
 * - Adaptive padding based on window size
 * - Vertical centering with horizontal alignment
 *
 * Layout Details:
 * - Content width: 65% of screen width (max 900dp recommended)
 * - Height constraint: 90% for balanced appearance
 * - Horizontally and vertically centered
 * - Large padding for desktop UI
 * - Supports high-resolution displays
 * - Scrollable for content overflow
 * 
 * Animation Sizing:
 * - Desktop: 400.dp
 * - Large size for prominent display on desktop
 */
@Composable
fun OnboardingScreenDesktop(navController: NavController? = null) {
    // Desktop-specific animation sizing
    val desktopAnimationSize = 400.dp
    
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
                .fillMaxWidth(0.65f)
                .fillMaxHeight(0.9f)
                .verticalScroll(rememberScrollState())
                .padding(
                    horizontal = 64.dp,
                    vertical = SemanticSpacing.verticalScreenPadding
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OnboardingScreenContent(
                modifier = Modifier.fillMaxSize(),
                animationSize = desktopAnimationSize,
                onSkipClick = {
                    print("Skip clicked - Desktop")
                    // TODO: Implement navigation to home or next screen
                },
                onGetStartedClick = {
                    print("Get Started clicked - Desktop")
                    // TODO: Implement navigation logic
                },
            )
        }
    }
}
