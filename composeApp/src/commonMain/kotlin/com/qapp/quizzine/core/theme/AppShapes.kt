package com.qapp.quizzine.core.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/**
 * Quizzine Design System - Shape Tokens
 * Production-ready shape definitions for consistent component styling
 * Provides reusable corner radius shapes for common components
 */

// ==================== Corner Radius Definitions ====================
/**
 * Reusable shape definitions for consistent styling across components
 * Based on Material Design 3 guidelines
 */
object ShapeTokens {
    // Basic shapes by size
    val none: Shape = RoundedCornerShape(0.dp)
    val small: Shape = RoundedCornerShape(4.dp)
    val medium: Shape = RoundedCornerShape(8.dp)
    val mediumLarge: Shape = RoundedCornerShape(10.dp)
    val large: Shape = RoundedCornerShape(12.dp)
    val extraLarge: Shape = RoundedCornerShape(16.dp)
    val full: Shape = RoundedCornerShape(999.dp)  // Fully circular
    
    // Component-specific shapes
    val button: Shape = RoundedCornerShape(16.dp)
    val card: Shape = RoundedCornerShape(16.dp)
    val chip: Shape = RoundedCornerShape(8.dp)
    val dialog: Shape = RoundedCornerShape(16.dp)
    val textField: Shape = RoundedCornerShape(16.dp)
    val fab: Shape = RoundedCornerShape(999.dp)  // Perfect circle
    
    // Bottom sheet (only top corners rounded)
    val bottomSheet: Shape = RoundedCornerShape(
        topStart = 16.dp,
        topEnd = 16.dp,
        bottomStart = 0.dp,
        bottomEnd = 0.dp
    )
}

// ==================== Material Design 3 Standard Shapes ====================
/**
 * Material Design 3 standard shapes for use with MaterialTheme
 * Maps to the standard Material shapes: extraSmall, small, medium, large
 */
internal val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),      // Very small components
    small = RoundedCornerShape(8.dp),           // Small components (chips)
    medium = RoundedCornerShape(12.dp),         // Medium components (buttons)
    large = RoundedCornerShape(16.dp)           // Large components (cards)
)
