package com.qapp.quizzine.core.shared.components.chip

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qapp.quizzine.core.theme.Spacing
import com.qapp.quizzine.core.theme.ShapeTokens

/**
 * Quizzine Chip Component
 * Material Design 3 compliant chip with multiple variants
 * Supports filter, input, suggestion, and action chips
 */

enum class ChipVariant {
    FILLED,     // Filled chip
    OUTLINED,   // Outlined chip
    ELEVATED,   // Elevated chip
}

/**
 * App Chip - compact, clickable component
 */
@Composable
fun AppChip(
    label: String,
    modifier: Modifier = Modifier,
    variant: ChipVariant = ChipVariant.FILLED,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null,
    onRemove: (() -> Unit)? = null,
) {
    val shape = ShapeTokens.chip
    val interactionSource = remember { MutableInteractionSource() }

    val (backgroundColor, textColor, borderColor) = when (variant) {
        ChipVariant.FILLED -> Triple(
            MaterialTheme.colorScheme.primaryContainer,
            MaterialTheme.colorScheme.onPrimaryContainer,
            Color.Transparent,
        )

        ChipVariant.OUTLINED -> Triple(
            MaterialTheme.colorScheme.surface,
            MaterialTheme.colorScheme.onSurface,
            MaterialTheme.colorScheme.outline,
        )

        ChipVariant.ELEVATED -> Triple(
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer,
            Color.Transparent,
        )
    }

    Box(
        modifier = modifier
            .background(
                color = backgroundColor,
                shape = shape,
            )
            .then(
                if (borderColor != Color.Transparent) {
                    Modifier.border(
                        width = 1.dp,
                        color = borderColor,
                        shape = shape,
                    )
                } else {
                    Modifier
                }
            )
            .then(
                if (onClick != null && enabled) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = onClick,
                    )
                } else {
                    Modifier
                }
            )
            .padding(
                horizontal = Spacing.md,
                vertical = Spacing.sm,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = textColor,
        )

        if (onRemove != null) {
            Text(
                text = "✕",
                style = MaterialTheme.typography.labelMedium,
                color = textColor,
                fontSize = 16.sp,
                modifier = Modifier
                    .padding(start = Spacing.xs)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onRemove,
                    ),
            )
        }
    }
}

/**
 * Filled chip variant
 */
@Composable
fun FilledChip(
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null,
    onRemove: (() -> Unit)? = null,
) {
    AppChip(
        label = label,
        modifier = modifier,
        variant = ChipVariant.FILLED,
        enabled = enabled,
        onClick = onClick,
        onRemove = onRemove,
    )
}

/**
 * Outlined chip variant
 */
@Composable
fun OutlinedChip(
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null,
    onRemove: (() -> Unit)? = null,
) {
    AppChip(
        label = label,
        modifier = modifier,
        variant = ChipVariant.OUTLINED,
        enabled = enabled,
        onClick = onClick,
        onRemove = onRemove,
    )
}

/**
 * Elevated chip variant
 */
@Composable
fun ElevatedChip(
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null,
    onRemove: (() -> Unit)? = null,
) {
    AppChip(
        label = label,
        modifier = modifier,
        variant = ChipVariant.ELEVATED,
        enabled = enabled,
        onClick = onClick,
        onRemove = onRemove,
    )
}





