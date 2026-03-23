package com.qapp.quizzine.core.shared.components.card

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.qapp.quizzine.core.theme.ElevationLevels
import com.qapp.quizzine.core.theme.Spacing
import com.qapp.quizzine.core.theme.ShapeTokens

/**
 * Quizzine Card Component
 * Material Design 3 compliant card with multiple variants
 * Supports elevated, filled, and outlined card styles
 */

enum class CardVariant {
    ELEVATED,   // Card with elevation/shadow
    FILLED,     // Card with solid background
    OUTLINED,   // Card with border outline
}

/**
 * Elevated Card - default card style with shadow
 */
@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    variant: CardVariant = CardVariant.ELEVATED,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    val shape = ShapeTokens.card
    val backgroundColor = MaterialTheme.colorScheme.surface

    when (variant) {
        CardVariant.ELEVATED -> {
            Card(
                modifier = modifier.then(
                    if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
                ),
                shape = shape,
                colors = CardDefaults.cardColors(
                    containerColor = backgroundColor,
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = ElevationLevels.subtle,
                    pressedElevation = ElevationLevels.light,
                ),
            ) {
                content()
            }
        }

        CardVariant.FILLED -> {
            Box(
                modifier = modifier
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = shape,
                    )
                    .then(
                        if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
                    )
                    .padding(Spacing.md),
            ) {
                content()
            }
        }

        CardVariant.OUTLINED -> {
            Box(
                modifier = modifier
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outline,
                        shape = shape,
                    )
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = shape,
                    )
                    .then(
                        if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
                    )
                    .padding(Spacing.md),
            ) {
                content()
            }
        }
    }
}

/**
 * Elevated card variant - preferred default
 */
@Composable
fun ElevatedCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    AppCard(
        modifier = modifier,
        variant = CardVariant.ELEVATED,
        onClick = onClick,
        content = content,
    )
}

/**
 * Filled card variant
 */
@Composable
fun FilledCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    AppCard(
        modifier = modifier,
        variant = CardVariant.FILLED,
        onClick = onClick,
        content = content,
    )
}

/**
 * Outlined card variant
 */
@Composable
fun OutlinedCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    AppCard(
        modifier = modifier,
        variant = CardVariant.OUTLINED,
        onClick = onClick,
        content = content,
    )
}




