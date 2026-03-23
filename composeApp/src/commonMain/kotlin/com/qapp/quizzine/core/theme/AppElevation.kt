package com.qapp.quizzine.core.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Quizzine Design System - Elevation & Shadow System
 * Production-ready elevation system following Material Design 3 guidelines
 * Creates visual depth and hierarchy using shadow elevation levels
 */

// ==================== Elevation Levels (Material Design 3) ====================
/**
 * Standard elevation values for components
 * Level 0 = flat, Level 5 = maximum depth
 */
object ElevationLevels {
    val flat: Dp = 0.dp        // Level 0 - No elevation
    val subtle: Dp = 1.dp      // Level 1 - Subtle shadow (buttons, chips)
    val light: Dp = 3.dp       // Level 2 - Light shadow (cards)
    val medium: Dp = 6.dp      // Level 3 - Medium shadow (prominent components)
    val strong: Dp = 8.dp      // Level 4 - Strong shadow (FAB, app bar scrolled)
    val extra: Dp = 12.dp      // Level 5 - Extra strong shadow (modals, dialogs)
}

// ==================== Component-Specific Elevation ====================
/**
 * Semantic elevation values for specific component types
 * Use these for consistent elevation across the same component type
 * Note: These are reference values available for component implementations
 */
object ComponentElevation {
    // Modal/Overlay components (highest elevation)
    val dialog = ElevationLevels.extra         // Modal dialogs
    val bottomSheet = ElevationLevels.extra    // Bottom sheets
    val dropdown = ElevationLevels.extra       // Dropdown menus
    
    // Floating components
    val fab = ElevationLevels.strong           // FAB standard elevation
    val fabActive = ElevationLevels.extra      // FAB when interacting
    val tooltip = ElevationLevels.strong       // Tooltips
    
    // Elevated/Interactive elements
    val appBarScrolled = ElevationLevels.strong // App bar when scrolled
    val snackbar = ElevationLevels.medium      // Snackbar notifications
    
    // Card/Surface components
    val cardElevated = ElevationLevels.light   // Elevated cards
    val cardHover = ElevationLevels.medium     // Cards on hover
    val chipElevated = ElevationLevels.subtle  // Elevated chips
    
    // Baseline components
    val appBar = ElevationLevels.light         // App bar default
    val badge = ElevationLevels.subtle         // Badges
    
    // Flat components
    val buttonElevated = ElevationLevels.subtle // Elevated buttons
    val chip = ElevationLevels.flat            // Flat chips
    val textField = ElevationLevels.flat       // Flat text fields
}

// ==================== Shadow Colors ====================
/**
 * Shadow colors for different elevation levels
 * Works with both light and dark themes
 * Format: Color(0xAARRGGBB) where AA is opacity percentage
 * Available for custom shadow implementations
 */
object ShadowColors {
    val shadowNone = Color(0x00000000)      // No shadow (0% opacity)
    val shadowLevel1 = Color(0x0F000000)    // Very subtle (6% opacity)
    val shadowLevel2 = Color(0x12000000)    // Light (7% opacity)
    val shadowLevel3 = Color(0x17000000)    // Medium (9% opacity)
    val shadowLevel4 = Color(0x1A000000)    // Strong (10% opacity)
    val shadowLevel5 = Color(0x1F000000)    // Extra strong (12% opacity)
}

// ==================== Animation Constants ====================
/**
 * Standard animation duration constants for elevation transitions
 */
object ElevationAnimation {
    const val durationMs = 150                  // ms - Standard elevation animation
    const val shortDurationMs = 100             // ms - Quick elevation changes
    const val longDurationMs = 300              // ms - Slow/deliberate elevation changes
}

// ==================== Layering/Z-Index System ====================
/**
 * Defines stacking order for overlapping components
 * Higher values appear above lower values
 * Use with Modifier.zIndex() for layering
 */
object LayeringSystem {
    const val background = 0                 // Main page background
    const val content = 10                   // Primary content and components
    const val elevated = 20                  // Elevated surfaces (cards)
    const val floating = 30                  // Floating action buttons, floating toolbars
    const val overlay = 40                   // Modals, dialogs, bottom sheets
    const val topmost = 50                   // Snackbars, tooltips (highest priority)
}


