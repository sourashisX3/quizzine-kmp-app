package com.qapp.quizzine.features.onboarding.presentation.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.qapp.quizzine.core.config.navigation.Route
import com.qapp.quizzine.core.responsive.LocalWindowSizeClass
import com.qapp.quizzine.core.responsive.ScreenType
import com.qapp.quizzine.core.responsive.getAdaptivePadding
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource
import quizzine.composeapp.generated.resources.Res
import quizzine.composeapp.generated.resources.dual_trophy

@Preview(showBackground = true)
@Composable
fun SplashScreenRoot() {
        SplashScreen(navController = null)
}

/**
 * Main Splash Screen Router
 * Routes to appropriate layout based on screen size
 */
@Composable
fun SplashScreen(navController: NavController? = null) {

    val windowSizeClass = LocalWindowSizeClass.current

    when (windowSizeClass.screenType) {
        ScreenType.MOBILE -> SplashScreenMobile(navController)
        ScreenType.MOBILE_LANDSCAPE -> SplashScreenMobile(navController)
        ScreenType.TABLET -> SplashScreenTablet(navController)
        ScreenType.DESKTOP -> SplashScreenDesktop(navController)
    }
}

// ==================== MOBILE SPLASH SCREEN ====================
/**
 * Mobile Splash Screen Layout
 * - Full screen with primary color background
 * - Centered title and description
 * - Scale & fade animation
 */
@Composable
private fun SplashScreenMobile(navController: NavController?) {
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

// ==================== TABLET SPLASH SCREEN ====================
/**
 * Tablet Splash Screen Layout
 * - Full screen with primary color background
 * - Centered content with max width
 * - Scale & fade animation
 */
@Composable
private fun SplashScreenTablet(navController: NavController?) {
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
                .padding(horizontal = 48.dp)
                .fillMaxSize(0.8f)
        )
    }
}

// ==================== DESKTOP SPLASH SCREEN ====================
/**
 * Desktop Splash Screen Layout
 * - Full screen with primary color background
 * - Centered content with max width constraint
 * - Scale & fade animation
 */
@Composable
private fun SplashScreenDesktop(navController: NavController?) {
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

// ==================== SHARED SPLASH CONTENT WITH ANIMATION ====================
/**
 * Shared splash screen content with animations
 *
 * Animation Details:
 * - Duration: 1000ms (1 second)
 * - Scale: 0.5 → 1.0
 * - Alpha: 0.0 → 1.0
 * - Delay before animation: 300ms
 * - Auto-navigate: After animation completes
 */
@Composable
private fun SplashScreenContent(
    navController: NavController?,
    modifier: Modifier = Modifier,
    animationDuration: Int = 1000,
    delayBeforeAnimation: Long = 300L,
    onAnimationComplete: (() -> Unit)? = null
) {
    // Animation state
    var isVisible by remember { mutableStateOf(false) }

    // Scale animation
    val scale by animateFloatAsState(
        targetValue = if (isVisible) 1.0f else 0.5f,
        animationSpec = tween(durationMillis = animationDuration),
        label = "splash_scale_animation"
    )

    // Alpha animation
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1.0f else 0.0f,
        animationSpec = tween(durationMillis = animationDuration),
        label = "splash_alpha_animation"
    )

    // Trigger animation and navigation
    LaunchedEffect(Unit) {
        delay(delayBeforeAnimation)
        isVisible = true

        // Auto-navigate after animation completes
        delay((animationDuration + 500).toLong())
        onAnimationComplete?.invoke()
        
        // Navigate to onboarding screen after animation
        navController?.navigate(Route.OnboardingRoute) {
            popUpTo(Route.SplashRoute) { inclusive = true }
        }
    }

    Column(
        modifier = modifier
            .scale(scale)
            .alpha(alpha),
        horizontalAlignment = CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // App Logo / Title
        Image(
            painter = painterResource(Res.drawable.dual_trophy),
            contentDescription = "App Logo",
            modifier = Modifier.size(240.dp)
        )
        Text(
            text = "Quizzine",
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.onPrimary
        )

        // Spacer
        Box(modifier = Modifier.padding(vertical = 16.dp))

        // App Description
        Text(
            text = "Master Your Knowledge",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
        )

        // Spacer
        Box(modifier = Modifier.padding(vertical = 8.dp))

        // Subtitle
        Text(
            text = "Interactive quizzes to test and improve your skills",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
        )
    }
}
