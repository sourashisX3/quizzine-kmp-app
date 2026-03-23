package com.qapp.quizzine.features.onboarding.data.local

import com.qapp.quizzine.features.onboarding.domain.model.OnboardingDataModel

/**
 * StaticData singleton providing onboarding content
 * Each page contains title, description, accent message, and icon references
 * Uses only common resources folder assets (trophy-ic.png, bulb_ic.png, etc.)
 */
object StaticData {
    val onboardingMessages = listOf(
        // Page 1: Smart Play Wins
        OnboardingDataModel(
            title = "Smart Play Wins",
            description = "Learn fast, think smart, win every challenge.",
            subtitle = "Play Smart Quiz Every Day",
            accentMessage = "Smart Play Wins",
            emoji = "🏆",
            iconResId = "trophy_ic"  // Using trophy-ic.png from common resources
        ),
        // Page 2: Discover Quizzes
        OnboardingDataModel(
            title = "Discover New Quizzes",
            description = "Explore a wide variety of quizzes across different categories and topics.",
            subtitle = "Expand Your Knowledge",
            emoji = "❓",
            iconResId = "bulb_ic"  // Using bulb_ic.png from common resources
        ),
        // Page 3: Track Progress
        OnboardingDataModel(
            title = "Track Your Progress",
            description = "Keep track of your quiz history, scores, and achievements.",
            subtitle = "Become Smarter Every Day",
            emoji = "✨",
            iconResId = "trophy_ic"  // Using trophy-ic.png from common resources
        )
    )
}