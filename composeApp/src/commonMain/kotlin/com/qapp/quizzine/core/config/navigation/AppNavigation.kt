package com.qapp.quizzine.core.config.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.qapp.quizzine.features.auth.presentation.screens.LoginScreenRoot
import com.qapp.quizzine.features.home.presentation.screens.HomeScreen
import com.qapp.quizzine.features.onboarding.presentation.screens.OnboardingScreen
import com.qapp.quizzine.features.onboarding.presentation.screens.SplashScreen

/**
 * Main navigation graph
 * Defines all routes and their destinations
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.QuizzineRoute
    ) {
        // ==================== QUIZZINE ROUTE (NESTED NAVIGATION) ====================
        navigation<Route.QuizzineRoute>(
            startDestination = Route.SplashRoute
        ) {
            // Splash Screen - Shows first, then navigates to Onboarding
            composable<Route.SplashRoute> {
                SplashScreen(navController = navController)
            }

            // Onboarding Screen
            composable<Route.OnboardingRoute> {
                OnboardingScreen(navController = navController)
            }

            // Login Screen
            composable<Route.LoginRoute> {
                LoginScreenRoot(
                    navController = navController
                )
            }

            // Register Screen
            composable<Route.RegisterRoute> {
                // TODO: Create RegisterScreen
            }

            // Home Screen
            composable<Route.HomeRoute> {
                HomeScreen()
            }
        }
    }
}