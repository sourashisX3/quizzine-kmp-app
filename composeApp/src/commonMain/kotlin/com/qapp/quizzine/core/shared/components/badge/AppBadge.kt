package com.qapp.quizzine.core.shared.components.badge

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.qapp.quizzine.core.theme.Spacing

/**
 * Quizzine Badge Component
 * Small visual indicators for status, counts, or notifications
 */

enum class BadgeVariant {
    ERROR,      // Error/destructive badge (red)
    SUCCESS,    // Success/positive badge (green)
    INFO,       // Informational badge (blue)
    WARNING,    // Warning badge (orange)
    NEUTRAL,    // Neutral badge (grey)
}

/**
 * Small circular badge for notifications
 */
@Composable
fun AppBadge(
    text: String,
    modifier: Modifier = Modifier,
    variant: BadgeVariant = BadgeVariant.ERROR,
) {
    val (backgroundColor, contentColor) = when (variant) {
        BadgeVariant.ERROR -> Pair(
            MaterialTheme.colorScheme.error,
            MaterialTheme.colorScheme.onError,
        )

        BadgeVariant.SUCCESS -> Pair(
            Color(0xFF4CAF50),
            Color.White,
        )

        BadgeVariant.INFO -> Pair(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.onPrimary,
        )

        BadgeVariant.WARNING -> Pair(
            Color(0xFFFFC107),
            Color(0xFF000000),
        )

        BadgeVariant.NEUTRAL -> Pair(
            MaterialTheme.colorScheme.surfaceVariant,
            MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }

    Box(
        modifier = modifier
            .background(
                color = backgroundColor,
                shape = CircleShape,
            )
            .size(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
        )
    }
}

/**
 * Large badge for displaying status or counts
 */
@Composable
fun LargeBadge(
    text: String,
    modifier: Modifier = Modifier,
    variant: BadgeVariant = BadgeVariant.ERROR,
) {
    val (backgroundColor, contentColor) = when (variant) {
        BadgeVariant.ERROR -> Pair(
            MaterialTheme.colorScheme.error,
            MaterialTheme.colorScheme.onError,
        )

        BadgeVariant.SUCCESS -> Pair(
            Color(0xFF4CAF50),
            Color.White,
        )

        BadgeVariant.INFO -> Pair(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.onPrimary,
        )

        BadgeVariant.WARNING -> Pair(
            Color(0xFFFFC107),
            Color(0xFF000000),
        )

        BadgeVariant.NEUTRAL -> Pair(
            MaterialTheme.colorScheme.surfaceVariant,
            MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }

    Box(
        modifier = modifier
            .background(
                color = backgroundColor,
                shape = CircleShape,
            )
            .padding(Spacing.sm),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = contentColor,
        )
    }
}

/**
 * Small dot badge for notifications
 */
@Composable
fun DotBadge(
    modifier: Modifier = Modifier,
    variant: BadgeVariant = BadgeVariant.ERROR,
) {
    val backgroundColor = when (variant) {
        BadgeVariant.ERROR -> MaterialTheme.colorScheme.error
        BadgeVariant.SUCCESS -> Color(0xFF4CAF50)
        BadgeVariant.INFO -> MaterialTheme.colorScheme.primary
        BadgeVariant.WARNING -> Color(0xFFFFC107)
        BadgeVariant.NEUTRAL -> MaterialTheme.colorScheme.surfaceVariant
    }

    Box(
        modifier = modifier
            .background(
                color = backgroundColor,
                shape = CircleShape,
            )
            .size(12.dp),
    )
}

