package com.qapp.quizzine.core.theme

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Quizzine Design System - Dimension Tokens
 * Comprehensive spacing, sizing, and typography values for consistent layouts
 * Following Material Design 3 8dp grid system
 */

// ==================== Spacing Scale ====================
// Base unit: 4dp (Material Design 3 standard)
object Spacing {
    val none = 0.dp      // No spacing
    val xs = 2.dp        // Extra small - minimal spacing
    val sm = 4.dp        // Small - base unit
    val md = 8.dp        // Medium - standard/default
    val lg = 12.dp       // Large
    val xl = 16.dp       // Extra large
    val xxl = 24.dp      // Extra extra large
    val xxxl = 32.dp     // Extra extra extra large
    val huge = 48.dp     // Huge spacing
    val mega = 64.dp     // Mega spacing
}

// ==================== Semantic Spacing ====================
// Use case-specific spacing for better consistency
object SemanticSpacing {

    val defaultScreenPadding = Spacing.md       // Standard padding for screen edges
    val horizontalScreenPadding = Spacing.xl       // Standard horizontal padding for screen edges
    val verticalScreenPadding = Spacing.md       // Standard vertical padding for screen edges

    val verticalPaddingRegular = Spacing.md       // Standard vertical padding between sections
    val verticalPaddingSmall = Spacing.sm    // Reduced vertical padding for compact layouts
    val verticalPaddingLarge = Spacing.lg      // Increased vertical padding for spacious layouts
    val horizontalPaddingRegular = Spacing.md       // Standard horizontal padding for content
    val horizontalPaddingSmall = Spacing.sm    // Reduced horizontal padding for compact layouts
    val horizontalPaddingLarge = Spacing.lg      // Increased horizontal padding for spacious layouts

    val containerPadding = Spacing.xxl      // Main content container padding
    val sectionPadding = Spacing.lg         // Section/group padding
    val cardPadding = Spacing.xl            // Card internal padding
    val componentPadding = Spacing.md       // Component internal padding
    val compactPadding = Spacing.sm         // Compact/dense spacing
    
    val containerMargin = Spacing.xxl       // Container margins
    val sectionMargin = Spacing.xl          // Section margins
    val componentMargin = Spacing.lg        // Component margins
}

// ==================== Typography Sizes ====================
object FontSizes {
    // Display sizes (largest) - for prominent headlines
    val displayLarge = 57.sp
    val displayMedium = 45.sp
    val displaySmall = 36.sp
    
    // Headline sizes - for section headers
    val headlineLarge = 32.sp
    val headlineMedium = 28.sp
    val headlineSmall = 24.sp
    
    // Title sizes - for content sections
    val titleLarge = 22.sp
    val titleMedium = 16.sp
    val titleSmall = 14.sp
    
    // Body sizes - for main content
    val bodyLarge = 16.sp
    val bodyMedium = 14.sp
    val bodySmall = 12.sp
    
    // Label sizes - for labels and badges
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
    // Button sizes - height values
    val buttonHeightSmall = 32.dp      // Compact button
    val buttonHeightMedium = 48.dp     // Standard button
    val buttonHeightLarge = 56.dp      // Large button
    val buttonHeightXL = 64.dp         // Extra large button
    
    val buttonMinWidth = 64.dp
    val buttonPaddingHorizontal = 24.dp
    val buttonPaddingVertical = 8.dp
    
    // Icon sizes
    val iconSmall = 16.dp
    val iconMedium = 24.dp
    val iconLarge = 32.dp
    val iconXL = 48.dp
    val iconButtonSize = 40.dp
    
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

// ==================== Border Sizes ====================
object BorderWidth {
    val thin = 0.5.dp      // Thin divider
    val light = 1.dp       // Light border
    val medium = 2.dp      // Medium border
    val bold = 3.dp        // Bold border
}

// ==================== Elevation Tokens ====================
object ElevationTokens {
    val levelNone = 0.dp    // No elevation
    val level1 = 1.dp       // Subtle shadow
    val level2 = 3.dp       // Light shadow
    val level3 = 6.dp       // Medium shadow
    val level4 = 8.dp       // Strong shadow
    val level5 = 12.dp      // Extra strong shadow
}

// ==================== Corner Radius ====================
object CornerRadius {
    val none = 0.dp
    val small = 4.dp        // Small components
    val medium = 8.dp       // Medium components (buttons)
    val large = 12.dp       // Large components
    val extraLarge = 16.dp  // Extra large components (cards)
    val full = 999.dp       // Fully circular/pill-shaped
}
