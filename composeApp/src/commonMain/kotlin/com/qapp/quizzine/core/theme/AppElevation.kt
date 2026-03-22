package com.qapp.quizzine.core.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Quizzine Design System - Elevation & Shadow Tokens
 * Production-ready elevation system following Material Design 3 guidelines
 * Used for creating depth and visual hierarchy in the UI
 */

// ==================== Material Elevation Levels ====================
object ElevationSystem {
    // Standard elevation values from Material Design 3
    object Level {
        val level0: Dp = 0.dp      // Flat/No elevation
        val level1: Dp = 1.dp      // Elevated buttons, suggestion chips
        val level2: Dp = 3.dp      // Cards, dialogs
        val level3: Dp = 6.dp      // Prominent buttons, raised components
        val level4: Dp = 8.dp      // FAB (Floating Action Button), top app bar
        val level5: Dp = 12.dp     // Bottom sheet, modal dialogs, menus
    }
}

// ==================== Component-Specific Elevation ====================
object ComponentElevation {
    // Surface elevations
    val surface = ElevationTokens.levelNone          // Main surface
    val surfaceLight = ElevationTokens.level1        // Slightly elevated surface
    
    // Button elevations
    val buttonDefault = ElevationTokens.levelNone    // Flat button
    val buttonElevated = ElevationTokens.level1      // Standard elevated button
    val buttonProminent = ElevationTokens.level3     // Prominent button
    
    // Card elevations
    val cardDefault = ElevationTokens.level1         // Default card
    val cardElevated = ElevationTokens.level2        // Elevated card (clickable)
    val cardPressed = ElevationTokens.level3         // Pressed state
    
    // FAB (Floating Action Button) elevation
    val fab = ElevationTokens.level4                 // FAB standard elevation
    val fabInteraction = ElevationTokens.level5      // FAB when interacting
    
    // App bar elevation
    val appBarDefault = ElevationTokens.level2       // Standard app bar
    val appBarScrolled = ElevationTokens.level4      // App bar when scrolled
    
    // Bottom sheet elevation
    val bottomSheetDefault = ElevationTokens.level5  // Standard bottom sheet
    
    // Dialog/Modal elevation
    val dialogDefault = ElevationTokens.level5       // Dialog standard
    
    // Chip elevation
    val chipDefault = ElevationTokens.levelNone      // Flat chip
    val chipElevated = ElevationTokens.level1        // Elevated chip
    
    // Text field elevation
    val textFieldDefault = ElevationTokens.levelNone // Flat text field
    val textFieldFocused = ElevationTokens.level1    // Focused state
    
    // Dropdown/Menu elevation
    val dropdownDefault = ElevationTokens.level3     // Dropdown menu
    val dropdownElevated = ElevationTokens.level5    // Elevated menu
    
    // Tooltip elevation
    val tooltipDefault = ElevationTokens.level4      // Tooltip
    
    // Snack bar elevation
    val snackbarDefault = ElevationTokens.level3     // Snack bar
    
    // Badge elevation
    val badgeDefault = ElevationTokens.level1        // Badge
}

// ==================== Shadow Configuration ====================
/**
 * Shadow colors for different elevations
 * Provides semantic shadow colors that work with both light and dark themes
 */
object ShadowColors {
    val shadow0 = Color(0x00000000)          // No shadow
    val shadow1 = Color(0x0F000000)          // Very subtle shadow (6% opacity)
    val shadow2 = Color(0x12000000)          // Light shadow (7% opacity)
    val shadow3 = Color(0x17000000)          // Medium shadow (9% opacity)
    val shadow4 = Color(0x1A000000)          // Strong shadow (10% opacity)
    val shadow5 = Color(0x1F000000)          // Extra strong shadow (12% opacity)
}

// ==================== Elevation Animation ====================
/**
 * Animation elevation changes for interactive components
 * Use these for smooth elevation transitions on user interactions
 */
object ElevationAnimation {
    // Transition timing for elevation changes
    val durationMs = 150                     // Milliseconds for elevation animation
    
    // Common elevation transitions
    object Hover {
        val from = ElevationTokens.levelNone  // Starting elevation (rest)
        val to = ElevationTokens.level2       // Elevated state (hover)
    }
    
    object Press {
        val from = ElevationTokens.level2     // Starting elevation (hover)
        val to = ElevationTokens.level1       // Pressed/compressed state
    }
    
    object FabInteraction {
        val from = ElevationTokens.level4     // Standard FAB elevation
        val to = ElevationTokens.level5       // Interacting elevation
    }
}

// ==================== Z-Index/Layering ====================
/**
 * Defines the stacking order (z-index) for different component layers
 * Higher values appear on top of lower values
 */
object LayeringSystem {
    val background = 0            // Main background
    val content = 10              // Primary content
    val elevated = 20             // Elevated surfaces (cards, surfaces)
    val floating = 30             // Floating components (FAB, floating buttons)
    val overlay = 40              // Overlays (modals, dialogs)
    val topmost = 50              // Top-most layer (snackbars, tooltips)
}

// ==================== Deprecated - Use ElevationTokens instead ====================
// Kept for backward compatibility
val AppElevation0 = ElevationTokens.levelNone
val AppElevation1 = ElevationTokens.level1
val AppElevation2 = ElevationTokens.level2
val AppElevation3 = ElevationTokens.level3
val AppElevation4 = ElevationTokens.level4
val AppElevation5 = ElevationTokens.level5


