package com.qapp.quizzine.core.responsive

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Responsive Layout Utilities
 * Production-ready helpers for responsive design in Compose Multiplatform
 *
 * Key Features:
 * - Single source of truth for breakpoints
 * - No scattered if-else checks
 * - MVI-friendly: pass WindowSizeClass down
 * - Easy to test and mock
 * - Follows Material Design 3 guidelines
 */

// ==================== Window Size Class Calculation ====================
/**
 * Calculate WindowSizeClass from screen dimensions
 *
 * Material Design 3 Breakpoints:
 * Width:
 *   - Compact: < 600 dp
 *   - Medium: 600 - 839 dp
 *   - Expanded: ≥ 840 dp
 *
 * Height:
 *   - Compact: < 480 dp
 *   - Medium: 480 - 899 dp
 *   - Expanded: ≥ 900 dp
 */
@Composable
fun calculateWindowSizeClass(): WindowSizeClass {
    var windowSizeClass = androidx.compose.runtime.remember {
        WindowSizeClass(
            widthSizeClass = WindowWidthSizeClass.Compact,
            heightSizeClass = WindowHeightSizeClass.Medium
        )
    }
    
    BoxWithConstraints {
        windowSizeClass = WindowSizeClass(
            widthSizeClass = calculateWidthSizeClass(maxWidth),
            heightSizeClass = calculateHeightSizeClass(maxHeight)
        )
    }
    
    return windowSizeClass
}

/**
 * Calculate width size class based on screen width
 * Can be used in non-composable context if you have width value
 */
fun calculateWidthSizeClass(screenWidthDp: Dp): WindowWidthSizeClass = when {
    screenWidthDp < 600.dp -> WindowWidthSizeClass.Compact
    screenWidthDp < 840.dp -> WindowWidthSizeClass.Medium
    else -> WindowWidthSizeClass.Expanded
}

/**
 * Calculate height size class based on screen height
 * Can be used in non-composable context if you have height value
 */
fun calculateHeightSizeClass(screenHeightDp: Dp): WindowHeightSizeClass = when {
    screenHeightDp < 480.dp -> WindowHeightSizeClass.Compact
    screenHeightDp < 900.dp -> WindowHeightSizeClass.Medium
    else -> WindowHeightSizeClass.Expanded
}

// ==================== Adaptive Padding & Spacing ====================
/**
 * Get adaptive padding based on screen size
 * Follows Material Design 3 margin and padding guidelines
 */
fun getAdaptivePadding(windowSizeClass: WindowSizeClass): Dp = when {
    windowSizeClass.isCompactScreen() -> 16.dp    // Mobile: 16dp
    windowSizeClass.isMediumScreen() -> 24.dp     // Tablet: 24dp
    else -> 32.dp                                  // Desktop: 32dp
}

/**
 * Get adaptive gutter spacing (gap between columns/items)
 */
fun getAdaptiveGutterSpacing(windowSizeClass: WindowSizeClass): Dp = when {
    windowSizeClass.isCompactScreen() -> 8.dp
    windowSizeClass.isMediumScreen() -> 12.dp
    else -> 16.dp
}

/**
 * Get adaptive corner radius based on screen size
 */
fun getAdaptiveCornerRadius(windowSizeClass: WindowSizeClass): Dp = when {
    windowSizeClass.isCompactScreen() -> 8.dp
    windowSizeClass.isMediumScreen() -> 12.dp
    else -> 16.dp
}

// ==================== Adaptive Grid & Column Count ====================
/**
 * Get recommended column count for content grid
 *
 * Material Design 3 Grid System:
 * - Mobile (Compact): 4 columns
 * - Tablet (Medium): 8 columns
 * - Desktop (Expanded): 12 columns
 */
fun getAdaptiveColumnCount(windowSizeClass: WindowSizeClass): Int = when {
    windowSizeClass.isCompactScreen() -> 1    // Single column for mobile
    windowSizeClass.isMediumScreen() -> 2     // Two columns for tablet
    else -> 3                                  // Three columns for desktop
}

/**
 * Get recommended grid columns for Material Design 3 LazyGrid
 * Returns the actual number of columns for grid items
 */
fun getAdaptiveGridColumns(windowSizeClass: WindowSizeClass): Int = when {
    windowSizeClass.isCompactScreen() -> 2    // 2 items per row on mobile
    windowSizeClass.isMediumScreen() -> 4     // 4 items per row on tablet
    else -> 6                                  // 6 items per row on desktop
}

// ==================== Adaptive Content Width ====================
/**
 * Get maximum content width for readable text
 * Follows Material Design 3 readability guidelines
 */
fun getMaxContentWidth(windowSizeClass: WindowSizeClass): Dp = when {
    windowSizeClass.isCompactScreen() -> 400.dp   // Mobile: full width
    windowSizeClass.isMediumScreen() -> 600.dp    // Tablet: limited width
    else -> 1000.dp                                // Desktop: limited width
}

/**
 * Get safe area insets multiplier based on screen orientation
 * Useful for handling notches and safe areas
 */
fun getAdaptiveInsetMultiplier(windowSizeClass: WindowSizeClass): Float = when {
    windowSizeClass.isCompactScreen() -> 1.0f    // Full insets for phone
    else -> 0.8f                                  // Reduced insets for tablet/desktop
}

// ==================== Adaptive Navigation ====================
/**
 * Determine which navigation pattern to use
 * 
 * - Mobile: Bottom Navigation
 * - Tablet: Navigation Rail or Bottom Navigation
 * - Desktop: Drawer or Side Navigation
 */
enum class AdaptiveNavigationPattern {
    BOTTOM_NAVIGATION,  // Mobile
    NAVIGATION_RAIL,    // Tablet
    DRAWER,             // Desktop
    TOP_NAVIGATION      // Alternative for desktop
}

fun getAdaptiveNavigationPattern(windowSizeClass: WindowSizeClass): AdaptiveNavigationPattern =
    when {
        windowSizeClass.isCompactScreen() -> AdaptiveNavigationPattern.BOTTOM_NAVIGATION
        windowSizeClass.isMediumScreen() -> AdaptiveNavigationPattern.NAVIGATION_RAIL
        else -> AdaptiveNavigationPattern.DRAWER
    }

// ==================== Adaptive Layout Direction ====================
/**
 * Determine if content should use multi-pane layout
 * 
 * - Mobile (Compact): Single pane
 * - Tablet (Medium): Multi-pane
 * - Desktop (Expanded): Multi-pane with more space
 */
fun shouldUseMultiPaneLayout(windowSizeClass: WindowSizeClass): Boolean =
    windowSizeClass.widthSizeClass != WindowWidthSizeClass.Compact

/**
 * Get content area split ratio for multi-pane layouts
 * Returns ratio for master pane (content ratio = 1 - masterRatio)
 */
fun getMultiPaneSplitRatio(windowSizeClass: WindowSizeClass): Float = when {
    windowSizeClass.isMediumScreen() -> 0.4f   // 40/60 split on tablet
    else -> 0.35f                              // 35/65 split on desktop
}







