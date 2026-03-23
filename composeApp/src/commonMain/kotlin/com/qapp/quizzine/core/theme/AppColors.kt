package com.qapp.quizzine.core.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Quizzine Design System - Color Palette
 * Production-ready color system following Material Design 3 guidelines
 * Optimized with only colors actually used in the application
 */

// ==================== Primary Color Palette ====================
// Primary: Blue (Main brand color)
object PrimaryColors {
    val primary = Color(0xFF7EA9F1)           // Main primary - used in themes
    val primaryContainer = Color(0xFFE0E8FF)  // Container background
    val onPrimary = Color(0xFFFFFFFF)         // Text on primary
    val onPrimaryContainer = Color(0xFF001E3C) // Text on container
}

// ==================== Secondary Color Palette ====================
// Secondary: Light Blue (Supporting color)
object SecondaryColors {
    val secondary = Color(0xFFC4E7FF)     // Main secondary
    val secondaryContainer = Color(0xFFD1E9FF) // Container background
    val onSecondary = Color(0xFF001B3C)   // Text on secondary
    val onSecondaryContainer = Color(0xFFFFFFFF) // Text on container
}

// ==================== Tertiary Color Palette ====================
// Tertiary: Yellow/Gold (Accent color)
object TertiaryColors {
    val tertiary = Color(0xFFFBCA12)      // Main tertiary - Brand accent
    val tertiaryContainer = Color(0xFFFFEBC1) // Container background
    val onTertiary = Color(0xFF000000)    // Text on tertiary
    val onTertiaryContainer = Color(0xFF3D2C00) // Text on container
}

// ==================== Status/Semantic Colors ====================
// Used for conveying status and feedback to users
object StatusColors {
    // Success colors
    val success = Color(0xFF4CAF50)        // Success state
    val successContainer = Color(0xFFC8E6C9) // Success background
    
    // Error colors
    val error = Color(0xFFF44336)          // Error state
    val errorContainer = Color(0xFFFFEBEE) // Error background
    
    // Warning colors
    val warning = Color(0xFFFFC107)        // Warning state
    val warningContainer = Color(0xFFFFF9C4) // Warning background
    
    // Info colors
    val info = Color(0xFF2196F3)           // Info state
    val infoContainer = Color(0xFFE3F2FD)  // Info background
}

// ==================== Neutral Color Palette - Light Theme ====================
// Neutral colors for surfaces, backgrounds, text, and dividers
object NeutralColors {
    // Surface colors - used for interactive components
    val surface = Color(0xFFFFFFFF)        // Primary surface
    val surfaceDim = Color(0xFFF3F3F3)     // Dim/secondary surface
    
    // Background colors - used for page/screen backgrounds
    val background = Color(0xFFFAFAFA)     // Primary background
    
    // Text colors (Light theme)
    val onSurface = Color(0xFF1C1C1C)           // Primary text color
    val onSurfaceVariant = Color(0xFF49454E)    // Secondary text color
    val onBackground = Color(0xFF1C1C1C)        // Text on background
    
    // Outline and dividers
    val outline = Color(0xFF79747E)        // Border/divider color
    val outlineVariant = Color(0xFFCAC7D0) // Light border/divider
}

// ==================== Neutral Color Palette - Dark Theme ====================
// Dark theme specific neutral colors
object DarkNeutralColors {
    // Surface colors
    val surface = Color(0xFF121212)        // Primary surface
    val surfaceDim = Color(0xFF0F0F0F)     // Dim/secondary surface
    
    // Background colors
    val background = Color(0xFF0F0F0F)     // Primary background
    
    // Text colors (Dark theme)
    val onSurface = Color(0xFFE0E0E0)           // Primary text color
    val onSurfaceVariant = Color(0xFFCAC7D0)   // Secondary text color
    val onBackground = Color(0xFFE0E0E0)       // Text on background
    
    // Outline and dividers
    val outline = Color(0xFF79747E)        // Border/divider color
    val outlineVariant = Color(0xFF49454E) // Light border/divider
}

// ==================== Accent Colors ====================
// Supplementary accent colors for special UI elements
object AccentColors {
    val pink = Color(0xFFF69CE8)      // Pink accent
    val green = Color(0xFFC3F59E)     // Green accent
    val purple = Color(0xFFBB86FC)    // Purple accent
}

// ==================== Material Design 3 Light Color Scheme ====================
internal val LightColorScheme = lightColorScheme(
    // Primary colors
    primary = PrimaryColors.primary,
    primaryContainer = PrimaryColors.primaryContainer,
    onPrimary = PrimaryColors.onPrimary,
    onPrimaryContainer = PrimaryColors.onPrimaryContainer,
    
    // Secondary colors
    secondary = SecondaryColors.secondary,
    secondaryContainer = SecondaryColors.secondaryContainer,
    onSecondary = SecondaryColors.onSecondary,
    onSecondaryContainer = SecondaryColors.onSecondaryContainer,
    
    // Tertiary colors
    tertiary = TertiaryColors.tertiary,
    tertiaryContainer = TertiaryColors.tertiaryContainer,
    onTertiary = TertiaryColors.onTertiary,
    onTertiaryContainer = TertiaryColors.onTertiaryContainer,
    
    // Background and surface
    background = NeutralColors.background,
    onBackground = NeutralColors.onBackground,
    surface = NeutralColors.surface,
    onSurface = NeutralColors.onSurface,
    surfaceVariant = NeutralColors.surfaceDim,
    onSurfaceVariant = NeutralColors.onSurfaceVariant,
    
    // Outline and dividers
    outline = NeutralColors.outline,
    outlineVariant = NeutralColors.outlineVariant,
    
    // Error/status colors
    error = StatusColors.error,
    errorContainer = StatusColors.errorContainer,
    onError = PrimaryColors.onPrimary,
    onErrorContainer = StatusColors.error,
)

// ==================== Material Design 3 Dark Color Scheme ====================
internal val DarkColorScheme = darkColorScheme(
    // Primary colors
    primary = PrimaryColors.primary,
    primaryContainer = PrimaryColors.primaryContainer,
    onPrimary = TertiaryColors.onTertiary,
    onPrimaryContainer = PrimaryColors.primary,
    
    // Secondary colors
    secondary = SecondaryColors.secondary,
    secondaryContainer = SecondaryColors.secondaryContainer,
    onSecondary = TertiaryColors.onTertiary,
    onSecondaryContainer = SecondaryColors.secondary,
    
    // Tertiary colors
    tertiary = TertiaryColors.tertiary,
    tertiaryContainer = TertiaryColors.tertiaryContainer,
    onTertiary = TertiaryColors.onTertiary,
    onTertiaryContainer = TertiaryColors.tertiary,
    
    // Background and surface
    background = DarkNeutralColors.background,
    onBackground = DarkNeutralColors.onBackground,
    surface = DarkNeutralColors.surface,
    onSurface = DarkNeutralColors.onSurface,
    surfaceVariant = DarkNeutralColors.surfaceDim,
    onSurfaceVariant = DarkNeutralColors.onSurfaceVariant,
    
    // Outline and dividers
    outline = DarkNeutralColors.outline,
    outlineVariant = DarkNeutralColors.outlineVariant,
    
    // Error/status colors
    error = StatusColors.error,
    errorContainer = StatusColors.errorContainer,
    onError = TertiaryColors.onTertiary,
    onErrorContainer = StatusColors.success,
)