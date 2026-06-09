package com.qapp.quizzine.features.auth.data.datasources.remote

import com.qapp.quizzine.core.config.network.Endpoints
import com.qapp.quizzine.core.config.network.Endpoints.BASE_URL
import com.qapp.quizzine.core.config.network.client.safeCall
import com.qapp.quizzine.core.config.network.models.ApiResponse
import com.qapp.quizzine.core.config.network.models.DataError
import com.qapp.quizzine.core.config.network.models.Result
import com.qapp.quizzine.features.auth.data.dto.LoginResponseModel
import com.qapp.quizzine.features.auth.data.dto.LoginRequestModel
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class AuthenticationRemoteDataSourceImpl(
    private val httpClient: HttpClient
) : AuthenticationRemoteDataSource {
    override suspend fun login(loginRequestModel: LoginRequestModel): Result<ApiResponse<LoginResponseModel>, DataError.Remote> {
        return safeCall<ApiResponse<LoginResponseModel>> {
            httpClient.post(
                urlString = "$BASE_URL${Endpoints.LOGIN}"
            ) {
                setBody(loginRequestModel)
            }
        }
    }
}