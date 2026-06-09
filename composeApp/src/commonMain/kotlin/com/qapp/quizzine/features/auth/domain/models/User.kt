package com.qapp.quizzine.features.auth.domain.models

data class User(
    val username: String,
    val role: String,
    val email: String,
    val phoneNumber: String,
    val address: String,
    val profilePicture: String,
    val authToken: String,
    val refreshToken: String
)