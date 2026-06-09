package com.qapp.quizzine.core.config.network.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(
    @SerialName("statusCode") val statusCode: Int,
    @SerialName("message") val message: String,
    @SerialName("response") val response: T
)