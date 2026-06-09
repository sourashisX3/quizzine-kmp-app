package com.qapp.quizzine.features.auth.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestModel(
    @SerialName("username") val username: String,
    @SerialName("password") val password: String
)
