package com.qapp.quizzine.core.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier

/**
 * Quizzine App Theme - Complete Design System Integration
 * Production-ready theme with Material Design 3 guidelines
 * Supports both light and dark themes with automatic system theme detection
 */

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Select appropriate color scheme based on theme
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    
    // Create design system tokens
    val designTokens = DesignSystemTokens(
        colors = ColorTokens(),
        dimensions = DimensionTokens(),
        elevation = ElevationSystemTokens(),
        animation = AnimationTokens(),
    )

    // Provide theme and design tokens to composition tree
    CompositionLocalProvider(
        LocalDesignSystemTokens provides designTokens,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = appTypography(),
            shapes = AppShapes,
        ) {
            // Wrap content with a surface to ensure proper background
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background,
                content = content,
            )
        }
    }
}