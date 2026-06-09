package com.qapp.quizzine.features.auth.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseModel(
    @SerialName("username") val username: String,
    @SerialName("role") val role: String,
    @SerialName("email") val email: String,
    @SerialName("phoneNumber") val phoneNumber: String,
    @SerialName("address") val address: String,
    @SerialName("profilePicture") val profilePicture: String,
    @SerialName("authToken") val authToken: String,
    @SerialName("refreshToken") val refreshToken: String
)

/*
*"response": {
        "address": "Kharagpur, West Bengal, India",
        "authToken": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJzb3VyYXNoaXNAYWRtaW4iLCJyb2xlIjoiUk9MRV9BRE1JTiIsImlhdCI6MTc4MDY3NjE1NiwiZXhwIjoxNzgwNzEyMTU2fQ.gg2qed9LHx5uunKo9bJIrJ3CXvPhHUzgY-7FuENQVnk",
        "email": "sourashis16@gmail.com",
        "phoneNumber": "8597244620",
        "profilePicture": "",
        "refreshToken": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJzb3VyYXNoaXNAYWRtaW4iLCJpYXQiOjE3ODA2NzYxNTYsImV4cCI6MTc4MTI4MDk1Nn0.xRiRs_xmeBYHDMoWsymvsM6H6pKQCaiYzJrZ5kEvR9U",
        "role": "ROLE_ADMIN",
        "username": "sourashis@admin"
    }
*/