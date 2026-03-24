package com.qapp.quizzine.features.auth.domain.repository

interface AuthenticationRepository {

    suspend fun login(username: String, password: String): Result<String>

}