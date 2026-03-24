package com.qapp.quizzine.features.onboarding.presentation.screens.tablet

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
import com.qapp.quizzine.core.responsive.ScreenType
import com.qapp.quizzine.core.responsive.getAdaptivePadding
import com.qapp.quizzine.core.theme.SemanticSpacing
import com.qapp.quizzine.features.onboarding.presentation.screens.OnboardingScreenContent

// ==================== TABLET ONBOARDING SCREEN ====================
/**
 * Tablet Onboarding Screen Layout
 * - Full screen with background color
 * - Centered content with max-width constraint
 * - Adaptive padding based on screen size
 * - Vertical centering for better space utilization
 *
 * Layout Details:
 * - Content width: 85% of screen width
 * - Vertically centered for optimal viewing
 * - Adaptive padding adjusts for device-specific needs
 * - Safe area padding for notches/system UI
 * - Scrollable for overflow on small tablets
 * 
 * Animation Sizing:
 * - Tablet: 350.dp
 * - Optimized for tablet screen proportions
 */
@Composable
fun OnboardingScreenTablet(navController: NavController? = null) {
    // Tablet-specific animation sizing
    val tabletAnimationSize = 350.dp
    
    val windowSizeClass = LocalWindowSizeClass.current
    val adaptivePadding = getAdaptivePadding(windowSizeClass)
    
    // Responsive width constraint based on orientation
    val contentWidthFraction = if (windowSizeClass.screenType == ScreenType.TABLET) {
        0.85f  // 85% width for tablets
    } else {
        0.8f   // 80% for other sizes
    }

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
                .fillMaxWidth(contentWidthFraction)
                .fillMaxHeight(0.9f)
                .verticalScroll(rememberScrollState())
                .padding(
                    horizontal = SemanticSpacing.horizontalScreenPadding,
                    vertical = SemanticSpacing.verticalScreenPadding
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OnboardingScreenContent(
                modifier = Modifier.fillMaxSize(),
                animationSize = tabletAnimationSize,
                onSkipClick = {
                    print("Skip clicked - Tablet")
                    // TODO: Implement navigation to home or next screen
                },
                onGetStartedClick = {
                    print("Get Started clicked - Tablet")
                    // TODO: Implement navigation logic
                },
            )
        }
    }
}
