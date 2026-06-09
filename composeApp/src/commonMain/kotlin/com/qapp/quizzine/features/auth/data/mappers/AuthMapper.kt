package com.qapp.quizzine.features.auth.data.mappers

import com.qapp.quizzine.features.auth.data.dto.LoginResponseModel
import com.qapp.quizzine.features.auth.domain.models.User

fun LoginResponseModel.toUser(): User {
    return User(
        username = username,
        role = role,
        email = email,
        phoneNumber = phoneNumber,
        address = address,
        profilePicture = profilePicture,
        authToken = authToken,
        refreshToken = refreshToken
    )
}