package com.qapp.quizzine.core.shared.components.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.draw.shadow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.qapp.quizzine.core.theme.ComponentSize
import com.qapp.quizzine.core.theme.Spacing
import com.qapp.quizzine.core.theme.ShapeTokens
import com.qapp.quizzine.core.theme.ComponentElevation
import com.qapp.quizzine.core.theme.ElevationLevels

/**
 * Quizzine App Button Component
 * Material Design 3 compliant button with multiple variants
 * Supports primary, secondary, tertiary, and danger button types
 */

enum class ButtonVariant {
    PRIMARY,    // Main action button (filled)
    SECONDARY,  // Secondary action (outlined)
    TERTIARY,   // Tertiary action (text)
    DANGER,     // Destructive action
    SUCCESS,    // Positive/success action
    OUTLINE,    // New variant for outlined buttons (added for completeness)
    WITH_TRAILING_ICON, // New variant for buttons with trailing icons (added for completeness)
    WITH_LEADING_ICON,  // New variant for buttons with leading icons (added for completeness)
    WITH_ICON,          // New variant for buttons with icons only (added for completeness- both trailing and leading)
}

enum class ButtonSize {
    SMALL,      // Compact button
    MEDIUM,     // Standard button
    LARGE,      // Large button
}

/**
 * Primary button for main actions with optional icons and text
 * 
 * @param text Optional button text. If null, button can display only icons
 * @param onClick Callback when button is clicked
 * @param modifier Modifier for the button
 * @param variant The button variant (PRIMARY, SECONDARY, etc.)
 * @param size The button size (SMALL, MEDIUM, LARGE)
 * @param enabled Whether the button is enabled
 * @param isLoading Whether to show loading state
 * @param leadingIcon Optional composable for leading icon
 * @param trailingIcon Optional composable for trailing icon
 */
@Composable
fun AppButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String? = null,
    variant: ButtonVariant = ButtonVariant.PRIMARY,
    size: ButtonSize = ButtonSize.MEDIUM,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
) {
    val (backgroundColor, contentColor, borderColor) = when (variant) {
        ButtonVariant.PRIMARY -> Triple(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.onPrimary,
            Color.Transparent
        )
        ButtonVariant.SECONDARY -> Triple(
            Color.Transparent,
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.primary
        )
        ButtonVariant.TERTIARY -> Triple(
            Color.Transparent,
            MaterialTheme.colorScheme.primary,
            Color.Transparent
        )
        ButtonVariant.DANGER -> Triple(
            MaterialTheme.colorScheme.error,
            MaterialTheme.colorScheme.onError,
            Color.Transparent
        )
        ButtonVariant.SUCCESS -> Triple(
            Color(0xFF4CAF50),  // Success green
            Color.White,
            Color.Transparent
        )
        else -> Triple(  // OUTLINE, WITH_TRAILING_ICON, WITH_LEADING_ICON, WITH_ICON
            Color.Transparent,
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.primary
        )
    }

    val paddingHorizontal = when (size) {
        ButtonSize.SMALL -> Spacing.md
        ButtonSize.MEDIUM -> Spacing.lg
        ButtonSize.LARGE -> Spacing.xl
    }

    val textStyle = when (size) {
        ButtonSize.SMALL -> MaterialTheme.typography.labelMedium
        ButtonSize.MEDIUM -> MaterialTheme.typography.labelLarge
        ButtonSize.LARGE -> MaterialTheme.typography.labelLarge
    }

    val interactionSource = remember { MutableInteractionSource() }

    val isPressed = remember { mutableStateOf(false) }
    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction ->
            when (interaction) {
                is PressInteraction.Press -> isPressed.value = true
                is PressInteraction.Release, is PressInteraction.Cancel -> isPressed.value = false
                else -> {}
            }
        }
    }

    // Determine icon size based on button size
    val iconSize = when (size) {
        ButtonSize.SMALL -> 16.dp
        ButtonSize.MEDIUM -> 20.dp
        ButtonSize.LARGE -> 24.dp
    }

    Button(
        onClick = onClick,
        enabled = enabled && !isLoading,
        modifier = run {
            val baseElevation = when (variant) {
                ButtonVariant.PRIMARY -> ComponentElevation.buttonElevated
                ButtonVariant.SECONDARY -> ElevationLevels.flat
                ButtonVariant.TERTIARY -> ElevationLevels.flat
                ButtonVariant.DANGER -> ComponentElevation.buttonElevated
                ButtonVariant.SUCCESS -> ComponentElevation.buttonElevated
                else -> ElevationLevels.flat
            }
            val sizeHeight = when (size) {
                ButtonSize.SMALL -> ComponentSize.buttonHeightSmall
                ButtonSize.MEDIUM -> ComponentSize.buttonHeightMedium
                ButtonSize.LARGE -> ComponentSize.buttonHeightLarge
            }

            var result = modifier
            result = result.then(Modifier.height(sizeHeight))

            // Elevation animation: increase on press, decrease on release
            val targetElevation = if (isPressed.value && baseElevation > ElevationLevels.flat) {
                baseElevation + ElevationLevels.light  // Pressed state - increased elevation
            } else {
                baseElevation  // Rest state
            }

            val animatedElevation by animateDpAsState(targetElevation)

            if (animatedElevation > androidx.compose.ui.unit.Dp(0f)) {
                result = result.shadow(animatedElevation, shape = ShapeTokens.button)
            }

            result
        },
        shape = ShapeTokens.button,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = contentColor,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ),
        border = if (variant == ButtonVariant.SECONDARY) {
            BorderStroke(
                width = 1.5.dp,
                color = borderColor,
            )
        } else null,
        contentPadding = PaddingValues(
            horizontal = paddingHorizontal,
            vertical = Spacing.sm
        ),
        elevation = null,
        interactionSource = interactionSource,
    ) {
        if (isLoading) {
            AppButtonLoadingIndicator(size = size, color = contentColor)
        } else {
            // Content layout: leading icon, text, trailing icon
            Row(
                modifier = Modifier.then(
                    if (text.isNullOrEmpty() && leadingIcon == null && trailingIcon == null) {
                        Modifier
                    } else {
                        Modifier
                    }
                ),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // Leading Icon
                if (leadingIcon != null) {
                    androidx.compose.foundation.layout.Box(
                        modifier = Modifier
                            .size(iconSize)
                            .padding(end = if (text != null) Spacing.sm else 0.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        leadingIcon()
                    }
                }

                // Text
                if (!text.isNullOrEmpty()) {
                    Text(
                        text = text,
                        style = textStyle,
                        color = contentColor,
                    )
                }

                // Trailing Icon
                if (trailingIcon != null) {
                    androidx.compose.foundation.layout.Box(
                        modifier = Modifier
                            .size(iconSize)
                            .padding(start = if (text != null) Spacing.sm else 0.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        trailingIcon()
                    }
                }
            }
        }
    }
}

// Overload accepting UiText so callers can pass resource-backed text without
// resolving it themselves. This keeps stringResource() calls inside composables.
@Composable
fun AppButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: com.qapp.quizzine.core.shared.utils.UiText? = null,
    variant: ButtonVariant = ButtonVariant.PRIMARY,
    size: ButtonSize = ButtonSize.MEDIUM,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
) {
    val resolvedText = text?.asString()
    AppButton(
        text = resolvedText,
        onClick = onClick,
        modifier = modifier,
        variant = variant,
        size = size,
        enabled = enabled,
        isLoading = isLoading,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
    )
}

/**
 * Small loading spinner for use inside buttons
 */
@Composable
fun AppButtonLoadingIndicator(
    size: ButtonSize = ButtonSize.MEDIUM,
    color: Color = MaterialTheme.colorScheme.onPrimary,
) {
    val indicatorSize = when (size) {
        ButtonSize.SMALL -> 16.dp
        ButtonSize.MEDIUM -> 20.dp
        ButtonSize.LARGE -> 24.dp
    }

    CircularProgressIndicator(
        modifier = Modifier
            .padding(Spacing.sm)
            .size(indicatorSize),
        color = color,
        strokeWidth = 2.dp,
    )
}