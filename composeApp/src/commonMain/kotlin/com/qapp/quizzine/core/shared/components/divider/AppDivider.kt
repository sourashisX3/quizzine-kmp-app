package com.qapp.quizzine.core.shared.components.divider

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.qapp.quizzine.core.theme.BorderWidth

/**
 * Quizzine Divider Component
 * Material Design 3 compliant divider for separating content
 */

/**
 * Horizontal divider line
 */
@Composable
fun AppDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = BorderWidth.thin,
    color: Color = MaterialTheme.colorScheme.outline,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(thickness)
            .background(color),
    )
}

/**
 * Vertical divider line
 */
@Composable
fun VerticalDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = BorderWidth.thin,
    color: Color = MaterialTheme.colorScheme.outline,
) {
    Box(
        modifier = modifier
            .background(color)
            .width(thickness),
    )
}

/**
 * Variant without fill
 */
@Composable
fun LightDivider(
    modifier: Modifier = Modifier,
) {
    AppDivider(
        modifier = modifier,
        color = MaterialTheme.colorScheme.outlineVariant,
    )
}



