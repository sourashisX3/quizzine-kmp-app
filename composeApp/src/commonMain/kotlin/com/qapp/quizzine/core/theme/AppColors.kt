package com.qapp.quizzine.core.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Quizzine Design System - Color Palette
 */

// ==================== Primary Color Palette ====================
// Primary: Blue (Main brand color)
object PrimaryColors {
    val primary = Color(0xFF7EA9F1)      // Main primary
    val primaryDark = Color(0xFF4A7FD6)  // Darker shade
    val primaryLight = Color(0xFFB8D4FF) // Lighter shade
    val primaryContainer = Color(0xFFE0E8FF)
    val onPrimary = Color(0xFFFFFFFF)
    val onPrimaryContainer = Color(0xFF001E3C)
}

// ==================== Secondary Color Palette ====================
// Secondary: Light Blue (Supporting color)
object SecondaryColors {
    val secondary = Color(0xFFC4E7FF)    // Main secondary
    val secondaryDark = Color(0xFF7CB8E8)
    val secondaryLight = Color(0xFFE8F4FF)
    val secondaryContainer = Color(0xFFD1E9FF)
    val onSecondary = Color(0xFF001B3C)
    val onSecondaryContainer = Color(0xFFFFFFFF)
}

// ==================== Tertiary Color Palette ====================
// Tertiary: Yellow/Gold (Accent color)
object TertiaryColors {
    val tertiary = Color(0xFFFBCA12)     // Main tertiary
    val tertiaryDark = Color(0xFFD4A400)
    val tertiaryLight = Color(0xFFFFE5A3)
    val tertiaryContainer = Color(0xFFFFEBC1)
    val onTertiary = Color(0xFF000000)
    val onTertiaryContainer = Color(0xFF3D2C00)
}

// ==================== Semantic Status Colors ====================
object StatusColors {
    val success = Color(0xFF4CAF50)      // Success/Good
    val successLight = Color(0xFFC8E6C9)
    val successDark = Color(0xFF2E7D32)
    
    val error = Color(0xFFF44336)        // Error/Danger
    val errorLight = Color(0xFFEF9A9A)
    val errorDark = Color(0xFFC62828)
    
    val warning = Color(0xFFFFC107)      // Warning/Caution
    val warningLight = Color(0xFFFFE082)
    val warningDark = Color(0xFFF57F17)
    
    val info = Color(0xFF2196F3)         // Info/Informational
    val infoLight = Color(0xFFBBDEFB)
    val infoDark = Color(0xFF1565C0)
}

// ==================== Neutral Color Palette ====================
object NeutralColors {
    // Surface colors
    val surface = Color(0xFFFFFFFF)
    val surfaceDim = Color(0xFFF3F3F3)
    val surfaceBright = Color(0xFFFFFFFF)
    
    // Background colors
    val background = Color(0xFFFAFAFA)
    val backgroundSecondary = Color(0xFFF5F5F5)
    
    // Text colors (Light theme)
    val onSurface = Color(0xFF1C1C1C)
    val onSurfaceVariant = Color(0xFF49454E)
    val onBackground = Color(0xFF1C1C1C)
    
    // Outline and dividers
    val outline = Color(0xFF79747E)
    val outlineVariant = Color(0xFFCAC7D0)
    val outlineLight = Color(0xFFD5D5D5)
    
    // Additional neutral shades
    val grey50 = Color(0xFFFAFAFA)
    val grey100 = Color(0xFFF5F5F5)
    val grey200 = Color(0xFFEEEEEE)
    val grey300 = Color(0xFFE0E0E0)
    val grey400 = Color(0xFFBDBDBD)
    val grey500 = Color(0xFF9E9E9E)
    val grey600 = Color(0xFF757575)
    val grey700 = Color(0xFF616161)
    val grey800 = Color(0xFF424242)
    val grey900 = Color(0xFF212121)
}

// ==================== Accent Colors ====================
object AccentColors {
    val pink = Color(0xFFF69CE8)
    val pinkLight = Color(0xFFFCC8E6)
    val pinkDark = Color(0xFFF050B0)
    
    val green = Color(0xFFC3F59E)
    val greenLight = Color(0xFFE8F5E9)
    val greenDark = Color(0xFF558B2F)
    
    val purple = Color(0xFFBB86FC)
    val purpleLight = Color(0xFFE1D5FF)
    val purpleDark = Color(0xFF6200EE)
}

// ==================== Dark Theme Color Palette ====================
object DarkNeutralColors {
    val surface = Color(0xFF121212)
    val surfaceDim = Color(0xFF0F0F0F)
    val surfaceBright = Color(0xFF1E1E1E)
    
    val background = Color(0xFF0F0F0F)
    val backgroundSecondary = Color(0xFF1A1A1A)
    
    val onSurface = Color(0xFFE0E0E0)
    val onSurfaceVariant = Color(0xFFCAC7D0)
    val onBackground = Color(0xFFE0E0E0)
    
    val outline = Color(0xFF79747E)
    val outlineVariant = Color(0xFF49454E)
    val outlineLight = Color(0xFF424242)
}

// ==================== Material Design 3 Light Color Scheme ====================
internal val LightColorScheme = lightColorScheme(
    primary = PrimaryColors.primary,
    primaryContainer = PrimaryColors.primaryContainer,
    onPrimary = PrimaryColors.onPrimary,
    onPrimaryContainer = PrimaryColors.onPrimaryContainer,
    
    secondary = SecondaryColors.secondary,
    secondaryContainer = SecondaryColors.secondaryContainer,
    onSecondary = SecondaryColors.onSecondary,
    onSecondaryContainer = SecondaryColors.onSecondaryContainer,
    
    tertiary = TertiaryColors.tertiary,
    tertiaryContainer = TertiaryColors.tertiaryContainer,
    onTertiary = TertiaryColors.onTertiary,
    onTertiaryContainer = TertiaryColors.onTertiaryContainer,
    
    background = NeutralColors.background,
    onBackground = NeutralColors.onBackground,
    
    surface = NeutralColors.surface,
    onSurface = NeutralColors.onSurface,
    surfaceVariant = NeutralColors.surfaceDim,
    onSurfaceVariant = NeutralColors.onSurfaceVariant,
    
    outline = NeutralColors.outline,
    outlineVariant = NeutralColors.outlineVariant,
    
    error = StatusColors.error,
    errorContainer = StatusColors.errorLight,
    onError = Color.White,
    onErrorContainer = StatusColors.errorDark,
)

// ==================== Material Design 3 Dark Color Scheme ====================
internal val DarkColorScheme = darkColorScheme(
    primary = PrimaryColors.primaryLight,
    primaryContainer = PrimaryColors.primaryDark,
    onPrimary = TertiaryColors.onTertiary,
    onPrimaryContainer = PrimaryColors.primaryLight,
    
    secondary = SecondaryColors.secondaryLight,
    secondaryContainer = SecondaryColors.secondaryDark,
    onSecondary = TertiaryColors.onTertiary,
    onSecondaryContainer = SecondaryColors.secondaryLight,
    
    tertiary = TertiaryColors.tertiaryLight,
    tertiaryContainer = TertiaryColors.tertiaryDark,
    onTertiary = TertiaryColors.onTertiary,
    onTertiaryContainer = TertiaryColors.tertiaryLight,
    
    background = DarkNeutralColors.background,
    onBackground = DarkNeutralColors.onBackground,
    
    surface = DarkNeutralColors.surface,
    onSurface = DarkNeutralColors.onSurface,
    surfaceVariant = DarkNeutralColors.surfaceDim,
    onSurfaceVariant = DarkNeutralColors.onSurfaceVariant,
    
    outline = DarkNeutralColors.outline,
    outlineVariant = DarkNeutralColors.outlineVariant,
    
    error = StatusColors.errorLight,
    errorContainer = StatusColors.errorDark,
    onError = TertiaryColors.onTertiary,
    onErrorContainer = StatusColors.errorLight,
)