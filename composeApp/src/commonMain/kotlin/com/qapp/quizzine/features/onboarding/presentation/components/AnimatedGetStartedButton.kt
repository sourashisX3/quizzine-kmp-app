package com.qapp.quizzine.features.onboarding.presentation.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.tooling.preview.Preview
import com.qapp.quizzine.core.theme.ComponentSize
import com.qapp.quizzine.core.theme.Spacing
import com.qapp.quizzine.core.shared.utils.UiText
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import quizzine.composeapp.generated.resources.Res
import quizzine.composeapp.generated.resources.bulb_ic
import quizzine.composeapp.generated.resources.get_started
import quizzine.composeapp.generated.resources.right_arrow

/**
 * Animated Get Started Button with continuous arrow animation
 * 
 * Features:
 * - Infinite pulse animation for the arrow icon
 * - Proper theme-aware colors
 * - Click interaction with scale feedback
 * - Semantic text using UiText for localization
 * 
 * Animation Details:
 * - Arrow bounces/scales continuously (0.5 to 1.0 scale)
 * - Duration: 800ms per cycle with reverse repeat
 * - Easing: FastOutSlowIn for smooth motion
 * - Button scale on press: 1.0 -> 0.95 -> 1.0 (150ms)
 */
@Composable
fun AnimatedGetStartedButton(
    modifier: Modifier = Modifier,
    text: UiText = UiText.StringResourceId(Res.string.get_started),
    onClick: () -> Unit = {},
) {
    // State for tracking press/click interaction
    val isPressed = remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }

    // Infinite repeating animation for arrow using InfiniteRepeatableSpec
    // Creates a continuous pulsing effect by reversing between 0 and 1
    val animatedArrowProgress = animateFloatAsState(
        targetValue = 1f,
        animationSpec = InfiniteRepeatableSpec(
            animation = tween<Float>(
                durationMillis = 800,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "arrow_animation"
    ).value

    // Button scale animation on press for haptic feedback
    val buttonScale = animateFloatAsState(
        targetValue = if (isPressed.value) 0.95f else 1.0f,
        animationSpec = tween(durationMillis = 150),
        label = "button_scale"
    ).value

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(ComponentSize.buttonHeightLarge)
            .background(
                color = MaterialTheme.colorScheme.onTertiary,
                shape = CircleShape
            )
            .clip(CircleShape)
            .scale(buttonScale)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = {
                    isPressed.value = true
                    onClick()
                    isPressed.value = false
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // Left Icon: Bulb circle
            CircleBulbIcon()

            // Spacing
            Spacer(modifier = Modifier.weight(0.1f))

            // Center Text: "Get Started"
            Text(
                text = text.asString(),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.padding(start = Spacing.md)
            )

            // Flexible spacer to push arrow right
            Spacer(modifier = Modifier.weight(1f))

            // Right Icon: Animated arrow
            AnimatedArrowIcon(progress = animatedArrowProgress)
        }
    }
}

/**
 * Animated arrow icon with pulsing scale effect
 *
 * Animation: Scales from 0.5 to 1.0 continuously
 * - At progress=0: scale=0.5 (smallest)
 * - At progress=0.5: scale=0.75 (mid)
 * - At progress=1: scale=1.0 (largest)
 * Then reverses back to 0.5
 */
@Composable
fun AnimatedArrowIcon(progress: Float) {
    // Convert progress (0->1) to scale (0.5->1.0)
    // This creates a smooth pulsing/breathing effect
    val scale = 0.5f + (progress * 0.5f)

    Image(
        painter = painterResource(Res.drawable.right_arrow),
        contentDescription = "Next",
        modifier = Modifier
            .size(ComponentSize.iconMedium)
            .scale(scale)
    )
}

/**
 * Circle background icon container with bulb icon
 * Uses tertiary color (yellow/gold) for visual appeal
 */
@Composable
fun CircleBulbIcon() {
    Box(
        modifier = Modifier
            .background(
                color = MaterialTheme.colorScheme.primary,
                shape = CircleShape
            )
            .size(ComponentSize.buttonHeightMedium)
            .clip(CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(Res.drawable.bulb_ic),
            contentDescription = "Lightbulb",
            modifier = Modifier
                .fillMaxHeight(0.6f)
                .size(ComponentSize.iconMedium)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF7EA9F1)
@Composable
fun AnimatedGetStartedButtonPreview() {
    AnimatedGetStartedButton()
}