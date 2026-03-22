package com.qapp.quizzine.core.theme

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Quizzine Design System - Dimension Tokens
 * Comprehensive spacing, sizing, and elevation values for consistent layouts
 */

// ==================== Spacing Scale ====================
// Follow 4dp base unit (Material Design 3)
object Spacing {
    val none = 0.dp
    val xs = 2.dp      // Extra small
    val sm = 4.dp      // Small
    val md = 8.dp      // Medium (base)
    val lg = 12.dp     // Large
    val xl = 16.dp     // Extra large
    val xxl = 24.dp    // Extra extra large
    val xxxl = 32.dp   // Extra extra extra large
    val huge = 48.dp   // Huge spacing
    val mega = 64.dp   // Mega spacing
}

// Backward compatibility aliases
val SmallSpacing = Spacing.sm
val MediumSpacing = Spacing.md
val LargeSpacing = Spacing.xl

// ==================== Padding Values ====================
object Padding {
    val container = Spacing.xxl      // Main container padding
    val section = Spacing.lg         // Section padding
    val card = Spacing.xl            // Card padding
    val component = Spacing.md       // Component internal padding
    val dense = Spacing.sm           // Compact spacing
}

// ==================== Margin Values ====================
object Margin {
    val container = Spacing.xxl      // Container margins
    val section = Spacing.xl         // Section margins
    val component = Spacing.lg       // Component margins
    val small = Spacing.md           // Small margins
}

// ==================== Typography Sizes ====================
object FontSizes {
    // Display sizes (largest)
    val displayLarge = 57.sp
    val displayMedium = 45.sp
    val displaySmall = 36.sp
    
    // Headline sizes (for prominent headings)
    val headlineLarge = 32.sp
    val headlineMedium = 28.sp
    val headlineSmall = 24.sp
    
    // Title sizes (for sections)
    val titleLarge = 22.sp
    val titleMedium = 16.sp
    val titleSmall = 14.sp
    
    // Body sizes (for main content)
    val bodyLarge = 16.sp
    val bodyMedium = 14.sp
    val bodySmall = 12.sp
    
    // Label sizes (for labels and badges)
    val labelLarge = 14.sp
    val labelMedium = 12.sp
    val labelSmall = 11.sp
}

// ==================== Line Heights ====================
object LineHeights {
    val display = 64.sp      // For display text
    val headline = 40.sp     // For headlines
    val title = 28.sp        // For titles
    val body = 24.sp         // For body text
    val label = 20.sp        // For labels
}

// ==================== Component Sizes ====================
object ComponentSize {
    // Button sizes
    val buttonHeightSmall = 32.dp
    val buttonHeightMedium = 40.dp
    val buttonHeightLarge = 48.dp
    val buttonHeightXL = 56.dp
    
    val buttonMinWidth = 64.dp
    val buttonPaddingHorizontal = 24.dp
    val buttonPaddingVertical = 8.dp
    
    // Icon sizes
    val iconSmall = 16.dp
    val iconMedium = 24.dp
    val iconLarge = 32.dp
    val iconXL = 48.dp
    
    // Card sizes
    val cardMinHeight = 56.dp
    val cardDefaultHeight = 120.dp
    val cardLargeHeight = 200.dp
    
    // Chip sizes
    val chipHeight = 32.dp
    val chipPadding = Spacing.md
    
    // Input field sizes
    val inputFieldHeight = 48.dp
    val inputFieldHeightSmall = 40.dp
    
    // List item sizes
    val listItemHeight = 56.dp
    val listItemHeightSmall = 48.dp
    val listItemHeightLarge = 72.dp
}

// ==================== Stroke/Border Sizes ====================
object BorderWidth {
    val thin = 0.5.dp        // Thin divider
    val light = 1.dp         // Light border
    val medium = 2.dp        // Medium border
    val bold = 3.dp          // Bold border
}

// ==================== Elevation/Shadow Tokens ====================
object ElevationTokens {
    val levelNone = 0.dp
    val level1 = 1.dp        // Subtle shadow
    val level2 = 3.dp        // Light shadow
    val level3 = 6.dp        // Medium shadow
    val level4 = 8.dp        // Strong shadow
    val level5 = 12.dp       // Extra strong shadow
}

// ==================== Gap/Divider Sizes ====================
object GapSize {
    val small = Spacing.sm
    val medium = Spacing.md
    val large = Spacing.lg
    val extraLarge = Spacing.xl
}

// ==================== Radius Tokens (for backward compatibility) ====================
object Radius {
    val none = 0.dp
    val small = 4.dp
    val medium = 8.dp
    val large = 12.dp
    val extraLarge = 16.dp
    val full = 999.dp  // Fully circular
}
