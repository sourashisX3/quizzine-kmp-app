package com.qapp.quizzine.core.responsive

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Production-Ready Responsive Layout Components
 * Handles different screen sizes with Material Design 3 patterns
 * 
 * Benefits:
 * - Reusable responsive patterns
 * - No if-else in UI code
 * - MVI-friendly
 * - Interview-ready architecture
 */

// ==================== Adaptive Full Screen Layout ====================
/**
 * Main app container that adapts based on screen size
 * 
 * Mobile: Full width, single column
 * Tablet: Full width with adaptive padding
 * Desktop: Constrained width with centered content
 */
@Composable
fun AdaptiveScaffold(
    modifier: Modifier = Modifier,
    content: @Composable (windowSizeClass: WindowSizeClass) -> Unit
) {
    val windowSizeClass = LocalWindowSizeClass.current
    val padding = getAdaptivePadding(windowSizeClass)
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(padding)
    ) {
        content(windowSizeClass)
    }
}

// ==================== Two Pane Layout (Master-Detail) ====================
/**
 * Master-Detail layout pattern
 * 
 * Mobile: Stack vertically
 * Tablet/Desktop: Side-by-side with split
 * 
 * Usage:
 * ```
 * MasterDetailLayout(
 *     master = { MasterPane() },
 *     detail = { DetailPane() }
 * )
 * ```
 */
@Composable
fun MasterDetailLayout(
    modifier: Modifier = Modifier,
    master: @Composable () -> Unit,
    detail: @Composable () -> Unit,
    dividerColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.outlineVariant
) {
    val windowSizeClass = LocalWindowSizeClass.current
    
    when {
        windowSizeClass.isCompactScreen() -> {
            // Mobile: Stack vertically
            Column(
                modifier = modifier.fillMaxSize()
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    master()
                }
                
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    detail()
                }
            }
        }
        
        else -> {
            // Tablet/Desktop: Side by side
            val splitRatio = getMultiPaneSplitRatio(windowSizeClass)
            
            Row(
                modifier = modifier.fillMaxSize()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(splitRatio)
                ) {
                    master()
                }
                
                // Divider
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .background(dividerColor)
                )
                
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(1 - splitRatio)
                ) {
                    detail()
                }
            }
        }
    }
}

// ==================== Three Pane Layout (Master-Content-Detail) ====================
/**
 * Three-pane layout for complex content
 * 
 * Mobile: Stack all vertically (scrollable)
 * Tablet: Master on left, Content in center
 * Desktop: Master, Content, Detail side by side
 */
@Composable
fun ThreePaneLayout(
    modifier: Modifier = Modifier,
    master: @Composable () -> Unit,
    content: @Composable () -> Unit,
    detail: @Composable () -> Unit,
    dividerColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.outlineVariant
) {
    val windowSizeClass = LocalWindowSizeClass.current
    
    when {
        windowSizeClass.isCompactScreen() -> {
            // Mobile: Stack vertically
            Column(modifier = modifier.fillMaxSize()) {
                Box(modifier = Modifier.weight(1f)) { master() }
                Box(modifier = Modifier.weight(1f)) { content() }
                Box(modifier = Modifier.weight(1f)) { detail() }
            }
        }
        
        windowSizeClass.isMediumScreen() -> {
            // Tablet: Master left, Content/Detail stacked right
            Row(modifier = modifier.fillMaxSize()) {
                Box(modifier = Modifier.weight(0.4f)) { master() }
                
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .background(dividerColor)
                )
                
                Column(modifier = Modifier.weight(0.6f)) {
                    Box(modifier = Modifier.weight(1f)) { content() }
                    Box(modifier = Modifier.weight(1f)) { detail() }
                }
            }
        }
        
        else -> {
            // Desktop: All three side by side
            Row(modifier = modifier.fillMaxSize()) {
                Box(modifier = Modifier.weight(0.33f)) { master() }
                
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .background(dividerColor)
                )
                
                Box(modifier = Modifier.weight(0.33f)) { content() }
                
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .background(dividerColor)
                )
                
                Box(modifier = Modifier.weight(0.34f)) { detail() }
            }
        }
    }
}

// ==================== Adaptive Row Layout ====================
/**
 * Row that adapts based on screen size
 * 
 * Mobile: Stacks vertically
 * Tablet/Desktop: Shows in row
 */
@Composable
fun AdaptiveRow(
    modifier: Modifier = Modifier,
    verticalAlignment: androidx.compose.ui.Alignment.Vertical = androidx.compose.ui.Alignment.Top,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    content: @Composable () -> Unit
) {
    val windowSizeClass = LocalWindowSizeClass.current
    val gutter = getAdaptiveGutterSpacing(windowSizeClass)
    
    if (windowSizeClass.isCompactScreen()) {
        // Mobile: Vertical stack
        Column(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(gutter)
        ) {
            content()
        }
    } else {
        // Tablet/Desktop: Horizontal row
        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(gutter),
            verticalAlignment = verticalAlignment
        ) {
            content()
        }
    }
}

// ==================== Adaptive Column Layout ====================
/**
 * Column with adaptive spacing based on screen size
 * Useful for consistent spacing across different devices
 */
@Composable
fun AdaptiveColumn(
    modifier: Modifier = Modifier,
    horizontalAlignment: androidx.compose.ui.Alignment.Horizontal = androidx.compose.ui.Alignment.Start,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    content: @Composable () -> Unit
) {
    val windowSizeClass = LocalWindowSizeClass.current
    val gutter = getAdaptiveGutterSpacing(windowSizeClass)
    
    Column(
        modifier = modifier,
        horizontalAlignment = horizontalAlignment,
        verticalArrangement = Arrangement.spacedBy(gutter)
    ) {
        content()
    }
}

// ==================== Content Max Width Container ====================
/**
 * Constrains content width for better readability on large screens
 * 
 * Mobile: Full width
 * Tablet: Limited width
 * Desktop: Limited width, centered
 */
@Composable
fun ResponsiveContentContainer(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val windowSizeClass = LocalWindowSizeClass.current
    val maxWidth = getMaxContentWidth(windowSizeClass)
    val padding = getAdaptivePadding(windowSizeClass)
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(padding),
        contentAlignment = androidx.compose.ui.Alignment.TopCenter
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = maxWidth)
        ) {
            content()
        }
    }
}

// ==================== Conditional Layout Rendering ====================
/**
 * Render different content based on screen size
 * 
 * Usage:
 * ```
 * ConditionalLayout(
 *     compact = { MobileLayout() },
 *     medium = { TabletLayout() },
 *     expanded = { DesktopLayout() }
 * )
 * ```
 */
@Composable
fun ConditionalLayout(
    modifier: Modifier = Modifier,
    compact: (@Composable () -> Unit)? = null,
    medium: (@Composable () -> Unit)? = null,
    expanded: (@Composable () -> Unit)? = null
) {
    val windowSizeClass = LocalWindowSizeClass.current
    
    Box(modifier = modifier) {
        when (windowSizeClass.widthSizeClass) {
            WindowWidthSizeClass.Compact -> compact?.invoke()
            WindowWidthSizeClass.Medium -> medium?.invoke() ?: compact?.invoke()
            WindowWidthSizeClass.Expanded -> expanded?.invoke() ?: medium?.invoke() ?: compact?.invoke()
        }
    }
}

// ==================== Screen Type Based Rendering ====================
/**
 * Render based on semantic screen type
 * More readable than WindowSizeClass for some use cases
 */
@Composable
fun ScreenTypeBasedLayout(
    modifier: Modifier = Modifier,
    onMobile: (@Composable () -> Unit)? = null,
    onTablet: (@Composable () -> Unit)? = null,
    onDesktop: (@Composable () -> Unit)? = null,
    onMobileLandscape: (@Composable () -> Unit)? = null
) {
    val windowSizeClass = LocalWindowSizeClass.current
    
    Box(modifier = modifier) {
        when (windowSizeClass.screenType) {
            ScreenType.MOBILE -> onMobile?.invoke()
            ScreenType.MOBILE_LANDSCAPE -> onMobileLandscape?.invoke() ?: onMobile?.invoke()
            ScreenType.TABLET -> onTablet?.invoke()
            ScreenType.DESKTOP -> onDesktop?.invoke()
        }
    }
}

// ==================== Helper Composable for Quick Dimension Access ====================
/**
 * Quick access to all responsive dimensions without prop drilling
 * Usage in any composable: val responsive = rememberResponsiveDimensions()
 */
@Composable
fun rememberResponsiveDimensions(): ResponsiveDimensions {
    val windowSizeClass = LocalWindowSizeClass.current
    
    return ResponsiveDimensions(
        padding = getAdaptivePadding(windowSizeClass),
        gutter = getAdaptiveGutterSpacing(windowSizeClass),
        cornerRadius = getAdaptiveCornerRadius(windowSizeClass),
        columnCount = getAdaptiveColumnCount(windowSizeClass),
        gridColumns = getAdaptiveGridColumns(windowSizeClass),
        maxContentWidth = getMaxContentWidth(windowSizeClass),
        navigationPattern = getAdaptiveNavigationPattern(windowSizeClass),
        windowSizeClass = windowSizeClass
    )
}

/**
 * Data class holding all responsive dimensions for current screen
 */
data class ResponsiveDimensions(
    val padding: androidx.compose.ui.unit.Dp,
    val gutter: androidx.compose.ui.unit.Dp,
    val cornerRadius: androidx.compose.ui.unit.Dp,
    val columnCount: Int,
    val gridColumns: Int,
    val maxContentWidth: androidx.compose.ui.unit.Dp,
    val navigationPattern: AdaptiveNavigationPattern,
    val windowSizeClass: WindowSizeClass
)



