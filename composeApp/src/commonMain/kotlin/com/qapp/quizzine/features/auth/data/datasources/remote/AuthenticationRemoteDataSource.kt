package com.qapp.quizzine.features.auth.data.datasources.remote

import com.qapp.quizzine.core.config.network.models.ApiResponse
import com.qapp.quizzine.core.config.network.models.DataError
import com.qapp.quizzine.core.config.network.models.Result
import com.qapp.quizzine.features.auth.data.dto.LoginResponseModel
import com.qapp.quizzine.features.auth.data.dto.LoginRequestModel

interface AuthenticationRemoteDataSource {
    suspend fun login(loginRequestModel: LoginRequestModel): Result<ApiResponse<LoginResponseModel>, DataError.Remote>
}
