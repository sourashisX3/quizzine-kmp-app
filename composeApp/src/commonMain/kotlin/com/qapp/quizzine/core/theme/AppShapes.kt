package com.qapp.quizzine.core.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/**
 * Quizzine Design System - Shape Tokens
 * Production-ready shape definitions for consistent component styling
 */

// ==================== Individual Shape Definitions ====================
object ShapeTokens {
    // Corner radius definitions
    val none: Shape = RoundedCornerShape(Radius.none)
    val extraSmall: Shape = RoundedCornerShape(Radius.small)
    val small: Shape = RoundedCornerShape(4.dp)
    val mediumSmall: Shape = RoundedCornerShape(6.dp)
    val medium: Shape = RoundedCornerShape(Radius.medium)
    val mediumLarge: Shape = RoundedCornerShape(10.dp)
    val large: Shape = RoundedCornerShape(Radius.large)
    val extraLarge: Shape = RoundedCornerShape(Radius.extraLarge)
    val full: Shape = RoundedCornerShape(Radius.full)
    
    // Component-specific shapes
    val button: Shape = RoundedCornerShape(Radius.medium)
    val card: Shape = RoundedCornerShape(Radius.extraLarge)
    val chip: Shape = RoundedCornerShape(Radius.medium)
    val dialog: Shape = RoundedCornerShape(Radius.extraLarge)
    val bottomSheet: Shape = RoundedCornerShape(topStart = Radius.extraLarge, topEnd = Radius.extraLarge)
    val fab: Shape = RoundedCornerShape(Radius.full)
    val textField: Shape = RoundedCornerShape(Radius.medium)
    val searchBar: Shape = RoundedCornerShape(Radius.medium)
}

// ==================== Material Design 3 Standard Shapes ====================
internal val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(Radius.small),     // 4.dp - very small components
    small = RoundedCornerShape(Radius.medium),          // 8.dp - small components like chips
    medium = RoundedCornerShape(Radius.large),          // 12.dp - medium components like buttons
    large = RoundedCornerShape(Radius.extraLarge)       // 16.dp - large components like cards
)
