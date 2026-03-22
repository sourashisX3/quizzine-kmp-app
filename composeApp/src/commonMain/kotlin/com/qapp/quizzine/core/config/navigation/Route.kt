package com.qapp.quizzine.core.config.navigation

import kotlinx.serialization.Serializable

sealed interface Route {

    @Serializable
    data object QuizzineRoute : Route

    @Serializable
    data object SplashRoute : Route

    @Serializable
    data object OnboardingRoute : Route

    @Serializable
    data object LoginRoute : Route

    @Serializable
    data object RegisterRoute : Route

    @Serializable
    data object HomeRoute : Route

}