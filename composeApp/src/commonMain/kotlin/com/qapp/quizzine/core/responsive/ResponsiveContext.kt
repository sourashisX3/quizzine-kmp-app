package com.qapp.quizzine.core.responsive

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Composition Local for WindowSizeClass
 * 
 * Provides single source of truth for responsive breakpoints across the app
 * No need to recalculate window size in every composable
 * Easy to mock in tests
 * Follows Compose best practices
 * MVI-friendly: pass through ViewModel or State
 */

val LocalWindowSizeClass = staticCompositionLocalOf<WindowSizeClass> {
    error(
        """
        Window Size Class not provided! 
        Make sure to wrap your content with ResponsiveLayoutProvider at app root.
        
        Example:
        @Composable
        fun App() {
            AppTheme {
                ResponsiveLayoutProvider {
                    // Your app content
                }
            }
        }
        """.trimIndent()
    )
}

/**
 * Provides WindowSizeClass to the entire composition tree
 * 
 * Usage:
 * ```
 * @Composable
 * fun App() {
 *     AppTheme {
 *         ResponsiveLayoutProvider {
 *             // Your app content here
 *             HomeScreen()
 *         }
 *     }
 * }
 * ```
 * 
 * Then in any composable:
 * ```
 * @Composable
 * fun HomeScreen() {
 *     val windowSizeClass = LocalWindowSizeClass.current
 *     
 *     when (windowSizeClass.screenType) {
 *         ScreenType.MOBILE -> MobileLayout()
 *         ScreenType.TABLET -> TabletLayout()
 *         ScreenType.DESKTOP -> DesktopLayout()
 *         else -> {}
 *     }
 * }
 * ```
 */
@Composable
fun ResponsiveLayoutProvider(
    content: @Composable () -> Unit
) {
    val windowSizeClass = calculateWindowSizeClass()
    
    CompositionLocalProvider(
        LocalWindowSizeClass provides windowSizeClass,
        content = content
    )
}

/**
 * Extension function for easier access to window size class
 * Makes code more readable
 */
@Composable
fun getCurrentWindowSizeClass(): WindowSizeClass =
    LocalWindowSizeClass.current

/**
 * Extension function to check if current screen is compact (mobile)
 */
@Composable
fun isCompactScreen(): Boolean =
    LocalWindowSizeClass.current.isCompactScreen()

/**
 * Extension function to check if current screen is medium (tablet)
 */
@Composable
fun isMediumScreen(): Boolean =
    LocalWindowSizeClass.current.isMediumScreen()

/**
 * Extension function to check if current screen is expanded (desktop)
 */
@Composable
fun isExpandedScreen(): Boolean =
    LocalWindowSizeClass.current.isExpandedScreen()

/**
 * Extension function for screen type
 */
@Composable
fun getCurrentScreenType(): ScreenType =
    LocalWindowSizeClass.current.screenType

