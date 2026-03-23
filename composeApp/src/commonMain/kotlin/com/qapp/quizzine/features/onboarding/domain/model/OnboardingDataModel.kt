package com.qapp.quizzine.features.onboarding.domain.model

/**
 * Enhanced OnboardingDataModel with icon support
 * Represents a single onboarding page with comprehensive content
 */
data class OnboardingDataModel(
    val title: String,
    val description: String,
    val subtitle: String = "",
    val iconResId: String? = null,  // Resource ID for drawable assets
    val emoji: String? = null,      // Fallback emoji if no asset
    val accentMessage: String? = null,  // Special featured message
    val backgroundColor: String? = null
)