package com.qapp.quizzine.features.auth.domain.models


/**
 * {
 *     "username": "sourashis@admin",
 *     "password": "Password@1",
 *     "email": "sourashis16@gmail.com",
 *     "phoneNumber": "8597244620",
 *     "address": "Kharagpur, West Bengal, India"
 * }
 */

data class SignUpRequestModel(
    val username: String,
    val password: String,
    val email: String,
    val phoneNumber: String,
    val address: String
)