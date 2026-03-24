package com.qapp.quizzine.features.onboarding.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.qapp.quizzine.core.constants.LottieAnimationsFilePaths
import com.qapp.quizzine.core.shared.utils.UiText
import com.qapp.quizzine.core.theme.Spacing
import io.github.alexzhirkevich.compottie.LottieCompositionSpec
import io.github.alexzhirkevich.compottie.animateLottieCompositionAsState
import io.github.alexzhirkevich.compottie.rememberLottieComposition
import io.github.alexzhirkevich.compottie.rememberLottiePainter
import quizzine.composeapp.generated.resources.Res
import quizzine.composeapp.generated.resources.welcome_message
import quizzine.composeapp.generated.resources.welcome_message_desc

/**
 * Onboarding Middle Section Component
 *
 * Displays:
 * - Animated Lottie animation (size controlled by parent layout)
 * - Welcome message title (center aligned)
 * - Welcome description (center aligned)
 *
 * Design System Integration:
 * - Uses semantic spacing for consistency
 * - Animation size controlled by parent layout (separation of concerns)
 * - Proper text alignment and color styling
 * - Responsive text sizing via Material3 typography
 *
 * Parameters:
 * - modifier: Customizable layout modifier
 * - animationSize: Device-specific animation size (passed from parent layout)
 */
@Composable
fun OnboardingMiddle(
    modifier: Modifier = Modifier,
    animationSize: Dp = 320.dp,  // Default size, overridden by layout files
) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Lottie animation
        val composition by rememberLottieComposition {
            val jsonString = Res.readBytes(LottieAnimationsFilePaths.PLAY_QUIZ).decodeToString()
            LottieCompositionSpec.JsonString(jsonString)
        }
        val progress by animateLottieCompositionAsState(
            composition = composition,
            iterations = Int.MAX_VALUE,
        )

        Image(
            painter = rememberLottiePainter(
                composition = composition,
                progress = { progress }
            ),
            contentDescription = "Lottie animation - Play Quiz",
            modifier = Modifier.size(animationSize)
        )

        // Welcome message title
        Spacer(modifier = Modifier.size(Spacing.md))

        Text(
            text = UiText.StringResourceId(Res.string.welcome_message).asString(),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.fillMaxWidth()
        )

        // Welcome description
        Spacer(modifier = Modifier.size(Spacing.sm))

        Text(
            text = UiText.StringResourceId(Res.string.welcome_message_desc).asString(),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
            modifier = Modifier.fillMaxWidth()
        )
    }
}
