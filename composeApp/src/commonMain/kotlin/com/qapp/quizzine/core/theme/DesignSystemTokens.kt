package com.qapp.quizzine.core.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Quizzine Design System - Unified Token Provider
 * Central hub for accessing all design tokens across the application
 * Follows Material Design 3 design system principles and best practices
 */

// ==================== Design System Context ====================
/**
 * Provides access to all design system tokens throughout the app
 * Can be extended to support themes, user preferences, or dynamic scaling
 */
data class DesignSystemTokens(
    // Color tokens
    val colors: ColorTokens = ColorTokens(),
    
    // Dimension tokens
    val dimensions: DimensionTokens = DimensionTokens(),
    
    // Elevation tokens
    val elevation: ElevationSystemTokens = ElevationSystemTokens(),
    
    // Animation tokens
    val animation: AnimationTokens = AnimationTokens(),
)

// ==================== Color Token Provider ====================
data class ColorTokens(
    // Primary colors
    val primary: Color = PrimaryColors.primary,
    val primaryContainer: Color = PrimaryColors.primaryContainer,
    val onPrimary: Color = PrimaryColors.onPrimary,
    val onPrimaryContainer: Color = PrimaryColors.onPrimaryContainer,
    
    // Secondary colors
    val secondary: Color = SecondaryColors.secondary,
    val secondaryContainer: Color = SecondaryColors.secondaryContainer,
    val onSecondary: Color = SecondaryColors.onSecondary,
    val onSecondaryContainer: Color = SecondaryColors.onSecondaryContainer,
    
    // Tertiary colors
    val tertiary: Color = TertiaryColors.tertiary,
    val tertiaryContainer: Color = TertiaryColors.tertiaryContainer,
    val onTertiary: Color = TertiaryColors.onTertiary,
    val onTertiaryContainer: Color = TertiaryColors.onTertiaryContainer,
    
    // Status colors
    val success: Color = StatusColors.success,
    val successContainer: Color = StatusColors.successContainer,
    val error: Color = StatusColors.error,
    val errorContainer: Color = StatusColors.errorContainer,
    val warning: Color = StatusColors.warning,
    val warningContainer: Color = StatusColors.warningContainer,
    val info: Color = StatusColors.info,
    val infoContainer: Color = StatusColors.infoContainer,
    
    // Neutral colors (Light Theme)
    val surface: Color = NeutralColors.surface,
    val surfaceDim: Color = NeutralColors.surfaceDim,
    val background: Color = NeutralColors.background,
    val onSurface: Color = NeutralColors.onSurface,
    val onSurfaceVariant: Color = NeutralColors.onSurfaceVariant,
    val onBackground: Color = NeutralColors.onBackground,
    val outline: Color = NeutralColors.outline,
    val outlineVariant: Color = NeutralColors.outlineVariant,
    
    // Dark Theme Colors
    val darkSurface: Color = DarkNeutralColors.surface,
    val darkSurfaceDim: Color = DarkNeutralColors.surfaceDim,
    val darkBackground: Color = DarkNeutralColors.background,
    val darkOnSurface: Color = DarkNeutralColors.onSurface,
    val darkOnSurfaceVariant: Color = DarkNeutralColors.onSurfaceVariant,
    val darkOnBackground: Color = DarkNeutralColors.onBackground,
    val darkOutline: Color = DarkNeutralColors.outline,
    val darkOutlineVariant: Color = DarkNeutralColors.outlineVariant,
    
    // Accent colors
    val pink: Color = AccentColors.pink,
    val green: Color = AccentColors.green,
    val purple: Color = AccentColors.purple,
)

// ==================== Dimension Token Provider ====================
data class DimensionTokens(
    // Spacing
    val spacing: SpacingTokens = SpacingTokens(),
    
    // Typography
    val fontSize: FontSizes = FontSizes,
    val lineHeight: LineHeights = LineHeights,
    
    // Component sizes
    val componentSize: ComponentSize = ComponentSize,
    
    // Borders and radius
    val borderWidth: BorderWidth = BorderWidth,
    val cornerRadius: CornerRadius = CornerRadius,
)

data class SpacingTokens(
    val xs: androidx.compose.ui.unit.Dp = Spacing.xs,
    val sm: androidx.compose.ui.unit.Dp = Spacing.sm,
    val md: androidx.compose.ui.unit.Dp = Spacing.md,
    val lg: androidx.compose.ui.unit.Dp = Spacing.lg,
    val xl: androidx.compose.ui.unit.Dp = Spacing.xl,
    val xxl: androidx.compose.ui.unit.Dp = Spacing.xxl,
    val xxxl: androidx.compose.ui.unit.Dp = Spacing.xxxl,
    val huge: androidx.compose.ui.unit.Dp = Spacing.huge,
    val mega: androidx.compose.ui.unit.Dp = Spacing.mega,
)

// ==================== Shape Token Provider ====================
// Note: ShapeTokens are defined in AppShapes.kt with individual shape definitions

// ==================== Elevation Token Provider ====================
data class ElevationSystemTokens(
    val flat: androidx.compose.ui.unit.Dp = ElevationLevels.flat,
    val subtle: androidx.compose.ui.unit.Dp = ElevationLevels.subtle,
    val light: androidx.compose.ui.unit.Dp = ElevationLevels.light,
    val medium: androidx.compose.ui.unit.Dp = ElevationLevels.medium,
    val strong: androidx.compose.ui.unit.Dp = ElevationLevels.strong,
    val extra: androidx.compose.ui.unit.Dp = ElevationLevels.extra,
)

// ==================== Animation Token Provider ====================
data class AnimationTokens(
    val durationShort: Int = 100,      // ms - Quick interactions
    val durationMedium: Int = 150,     // ms - Standard interactions
    val durationLong: Int = 300,       // ms - Complex animations
)

// ==================== Composition Local Providers ====================
val LocalDesignSystemTokens = staticCompositionLocalOf {
    DesignSystemTokens()
}

/**
 * Provides design system tokens to the composition tree
 * Can be used to override tokens for specific subtrees or themes
 */
@Composable
fun DesignSystemProvider(
    tokens: DesignSystemTokens = DesignSystemTokens(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalDesignSystemTokens provides tokens,
        content = content,
    )
}

// ==================== Best Practices Documentation ====================
/**
 * DESIGN SYSTEM USAGE GUIDE
 *
 * 1. COLOR USAGE:
 *    - Always use semantic color tokens instead of hard-coded colors
 *    - Use Primary for main brand colors
 *    - Use Secondary for supporting colors
 *    - Use Tertiary for accent colors
 *    - Use Status colors for feedback (success, error, warning, info)
 *    - Neutral colors for text and backgrounds
 *
 * 2. SPACING:
 *    - Use the Spacing object for all spacing and padding
 *    - Never hard-code dp values
 *    - Maintain visual hierarchy using consistent spacing scales
 *    - Use Spacing.md (8.dp) as the base unit
 *
 * 3. TYPOGRAPHY:
 *    - Use Material typography scale (Display, Headline, Title, Body, Label)
 *    - Always apply appropriate font weights from the scale
 *    - Never mix font families within the app
 *    - Use line heights from LineHeights object for proper text readability
 *
 * 4. SHAPES:
 *    - Use ShapeTokens for all corner radius values
 *    - Component-specific shapes: button, card, chip, dialog, etc.
 *    - Standard shapes: small, medium, large, extraLarge, full (circular)
 *
 * 5. ELEVATION:
 *    - Use ComponentElevation for semantic elevation values
 *    - Follow Material Design 3 elevation levels (0-5)
 *    - Apply elevation to create visual depth and hierarchy
 *
 * 6. THEME SUPPORT:
 *    - AppTheme automatically handles light/dark modes
 *    - All colors automatically adapt to theme
 *    - Use MaterialTheme.colorScheme for theme-aware colors
 *
 * 7. CONSISTENCY:
 *    - Always use design tokens instead of magic numbers
 *    - Document custom values that don't fit the design system
 *    - Review designs against the design system before implementation
 *    - Keep the design system updated as the product evolves
 *
 * EXAMPLE USAGE:
 *    Box(
 *        modifier = Modifier
 *            .padding(Spacing.md)
 *            .clip(ShapeTokens.medium)
 *            .background(MaterialTheme.colorScheme.primary)
 *            .height(ComponentSize.buttonHeightMedium),
 *        contentAlignment = Alignment.Center,
 *    ) {
 *        Text(
 *            text = "Button Text",
 *            style = MaterialTheme.typography.labelLarge,
 *            color = MaterialTheme.colorScheme.onPrimary,
 *        )
 *    }
 */


