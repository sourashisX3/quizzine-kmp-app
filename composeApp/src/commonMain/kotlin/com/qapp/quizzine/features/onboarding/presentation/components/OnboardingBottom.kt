package com.qapp.quizzine.features.onboarding.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.qapp.quizzine.core.theme.Spacing
import org.jetbrains.compose.resources.painterResource
import quizzine.composeapp.generated.resources.Res
import quizzine.composeapp.generated.resources.left_arrow

/**
 * Bottom navigation row for the onboarding screen
 * 
 * Contains:
 * - Left arrow button for previous page
 * - Flexible spacer
 * - Animated Get Started button taking remaining space
 */
@Composable
fun OnboardingBottom(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(Spacing.lg)
    ) {
        // Previous button
       /* AppIconButton(
            painter = painterResource(Res.drawable.left_arrow),
            contentDescription = "Previous",
            onClick = { print("Previous button clicked") },
            variant = IconButtonVariant.OUTLINED,
        )*/

        // Animated Get Started Button (takes remaining space)
        AnimatedGetStartedButton(
            modifier = Modifier.weight(1f),
            onClick = { /* TODO: Handle get started action */ },
        )
    }
}