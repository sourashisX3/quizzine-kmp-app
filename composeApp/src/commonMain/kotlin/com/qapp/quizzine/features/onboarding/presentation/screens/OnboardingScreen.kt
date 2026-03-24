package com.qapp.quizzine.features.onboarding.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.qapp.quizzine.core.responsive.LocalWindowSizeClass
import com.qapp.quizzine.core.responsive.ScreenType
import com.qapp.quizzine.core.shared.components.button.AppButton
import com.qapp.quizzine.core.shared.utils.UiText
import com.qapp.quizzine.core.theme.Spacing
import com.qapp.quizzine.features.onboarding.presentation.components.OnboardingHeader
import com.qapp.quizzine.features.onboarding.presentation.components.OnboardingMiddle
import com.qapp.quizzine.features.onboarding.presentation.screens.desktop.OnboardingScreenDesktop
import com.qapp.quizzine.features.onboarding.presentation.screens.mobile.OnboardingScreenMobile
import com.qapp.quizzine.features.onboarding.presentation.screens.tablet.OnboardingScreenTablet
import org.jetbrains.compose.resources.painterResource
import quizzine.composeapp.generated.resources.Res
import quizzine.composeapp.generated.resources.app_name
import quizzine.composeapp.generated.resources.get_started
import quizzine.composeapp.generated.resources.right_arrow


@Preview(showBackground = true)
@Composable
fun OnboardingScreenRoot() {
    OnboardingScreen(navController = null)
}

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


@Composable
fun OnboardingScreenContent(
    modifier: Modifier = Modifier,
    animationSize: Dp = 320.dp,
    onSkipClick: (() -> Unit)? = null,
    onGetStartedClick: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header section - Fixed height
        OnboardingHeader(
            modifier = Modifier.fillMaxWidth(),
            title = UiText.StringResourceId(Res.string.app_name),
            onSkipClick = onSkipClick ?: { print("Skip clicked") },
        )

        // Middle content section - Flexible/Centered using weight
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OnboardingMiddle(
                modifier = Modifier.fillMaxWidth(),
                animationSize = animationSize,
            )
        }

        Spacer(modifier = Modifier.height(Spacing.xl))

        // Bottom action button - Fixed height
        AppButton(
            modifier = Modifier
                .fillMaxWidth(),
            text = UiText.StringResourceId(Res.string.get_started),
            trailingIcon = {
                Icon(
                    painter = painterResource(Res.drawable.right_arrow),
                    contentDescription = null,
                )
            },
            onClick = onGetStartedClick ?: { print("Get Started clicked") },
        )
    }
}