package com.qapp.quizzine.features.auth.domain.repository

import com.qapp.quizzine.core.config.network.models.DataError
import com.qapp.quizzine.core.config.network.models.Result
import com.qapp.quizzine.features.auth.data.dto.LoginRequestModel
import com.qapp.quizzine.features.auth.domain.models.User

interface AuthenticationRepository {
    suspend fun login(loginRequestModel: LoginRequestModel): Result<User, DataError.Remote>
}