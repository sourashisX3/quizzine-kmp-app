package com.qapp.quizzine.features.onboarding.presentation.screens.mobile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.qapp.quizzine.core.config.navigation.Route
import com.qapp.quizzine.core.theme.SemanticSpacing
import com.qapp.quizzine.features.onboarding.presentation.screens.OnboardingScreenContent

@Composable
fun OnboardingScreenMobile(navController: NavController? = null) {
    val mobileAnimationSize = 280.dp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeContentPadding()
            .padding(
                horizontal = SemanticSpacing.horizontalScreenPadding,
                vertical = SemanticSpacing.verticalScreenPadding
            ),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OnboardingScreenContent(
            modifier = Modifier.weight(1f),
            animationSize = mobileAnimationSize,
            onSkipClick = {
                print("Skip clicked - Mobile")
                // TODO: Implement navigation to home or next screen
            },
            onGetStartedClick = {
                navController?.navigate(Route.LoginRoute)
            },
        )
    }
}
