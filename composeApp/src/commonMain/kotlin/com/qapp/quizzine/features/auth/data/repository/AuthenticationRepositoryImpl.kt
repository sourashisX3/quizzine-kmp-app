package com.qapp.quizzine.features.auth.data.repository

import com.qapp.quizzine.core.config.network.models.DataError
import com.qapp.quizzine.core.config.network.models.Result
import com.qapp.quizzine.core.config.network.models.map
import com.qapp.quizzine.features.auth.data.datasources.remote.AuthenticationRemoteDataSource
import com.qapp.quizzine.features.auth.data.mappers.toUser
import com.qapp.quizzine.features.auth.data.dto.LoginRequestModel
import com.qapp.quizzine.features.auth.domain.models.User
import com.qapp.quizzine.features.auth.domain.repository.AuthenticationRepository

class AuthenticationRepositoryImpl(
    private val remoteDataSource: AuthenticationRemoteDataSource
) : AuthenticationRepository {
    override suspend fun login(loginRequestModel: LoginRequestModel): Result<User, DataError.Remote> {
        return remoteDataSource.login(loginRequestModel).map { it.response.toUser() }
    }
}