package com.qapp.quizzine.core.responsive

/**
 * Material Design 3 - Window Size Classes
 * Production-ready responsive breakpoints following Material Design 3 guidelines
 *
 * Reference: https://m3.material.io/foundations/adaptive-design/overview
 *
 * Advantages over manual breakpoints:
 * - Official Material Design 3 standard
 * - Considers both width and height
 * - Handles device density automatically
 * - Supports foldable devices
 * - No maintenance burden with hardcoded values
 */

// ==================== Width Breakpoints ====================
/**
 * Material Design 3 Window Width Size Classes
 *
 * Compact: < 600 dp (phones in portrait)
 * Medium: 600 - 839 dp (phones in landscape, small tablets)
 * Expanded: ≥ 840 dp (tablets, desktops)
 */
enum class WindowWidthSizeClass {
    Compact,    // < 600 dp - Phone portrait
    Medium,     // 600 - 839 dp - Phone landscape, small tablet
    Expanded    // ≥ 840 dp - Tablet, desktop
}

// ==================== Height Breakpoints ====================
/**
 * Material Design 3 Window Height Size Classes
 *
 * Compact: < 480 dp (small phones)
 * Medium: 480 - 899 dp (standard phones)
 * Expanded: ≥ 900 dp (large tablets, large screens)
 */
enum class WindowHeightSizeClass {
    Compact,    // < 480 dp - Small phones
    Medium,     // 480 - 899 dp - Standard phones
    Expanded    // ≥ 900 dp - Large screens
}

// ==================== Combined Window Size Class ====================
/**
 * Combines width and height for complete responsive context
 * Useful for determining overall device category
 */
data class WindowSizeClass(
    val widthSizeClass: WindowWidthSizeClass,
    val heightSizeClass: WindowHeightSizeClass
) {
    /**
     * Convenience property to detect screen type
     * Useful for high-level layout decisions
     */
    val screenType: ScreenType
        get() = when {
            widthSizeClass == WindowWidthSizeClass.Compact -> ScreenType.MOBILE
            widthSizeClass == WindowWidthSizeClass.Medium && heightSizeClass == WindowHeightSizeClass.Compact -> ScreenType.MOBILE_LANDSCAPE
            widthSizeClass == WindowWidthSizeClass.Medium -> ScreenType.TABLET
            else -> ScreenType.DESKTOP
        }

    /**
     * Check if this is a small screen (phone-like)
     */
    fun isCompactScreen(): Boolean =
        widthSizeClass == WindowWidthSizeClass.Compact

    /**
     * Check if this is a medium screen (tablet)
     */
    fun isMediumScreen(): Boolean =
        widthSizeClass == WindowWidthSizeClass.Medium

    /**
     * Check if this is a large screen (desktop/large tablet)
     */
    fun isExpandedScreen(): Boolean =
        widthSizeClass == WindowWidthSizeClass.Expanded
}

// ==================== Screen Type Enum ====================
/**
 * High-level screen categorization for UI/UX decisions
 * More semantic than WindowSizeClass for business logic
 */
enum class ScreenType {
    MOBILE,              // Phone portrait
    MOBILE_LANDSCAPE,    // Phone landscape (might need different layout)
    TABLET,              // Tablet orientation
    DESKTOP              // Desktop/large screen
}

