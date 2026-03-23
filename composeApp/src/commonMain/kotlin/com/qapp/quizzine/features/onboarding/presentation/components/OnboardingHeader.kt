package com.qapp.quizzine.features.onboarding.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import quizzine.composeapp.generated.resources.Res
import quizzine.composeapp.generated.resources.dual_trophy

/**
 * Onboarding screen header with branding and skip action
 * 
 * Layout:
 * - Left: App name (Quizzine/Quivio) + trophy icon
 * - Right: Skip button
 * 
 * Design:
 * - Primary text color for title
 * - 40dp trophy icon
 * - Clickable skip button with body medium styling
 */
@Preview(showBackground = true)
@Composable
fun OnboardingHeaderPreview() {
    OnboardingHeader(
        modifier = Modifier,
        title = "Quivio",
        onSkipClick = {}
    )
}

@Composable
fun OnboardingHeader(
    modifier: Modifier,
    title: String,
    onSkipClick: () -> Unit
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )

            Image(
                painter = painterResource(Res.drawable.dual_trophy),
                contentDescription = "App Logo",
                modifier = Modifier.size(40.dp)
            )
        }
        Text(
            text = "Skip",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .clickable { onSkipClick() }
        )
    }
}