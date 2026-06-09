package com.qapp.quizzine.features.auth.domain.di

import com.qapp.quizzine.features.auth.data.datasources.remote.AuthenticationRemoteDataSource
import com.qapp.quizzine.features.auth.data.datasources.remote.AuthenticationRemoteDataSourceImpl
import com.qapp.quizzine.features.auth.data.repository.AuthenticationRepositoryImpl
import com.qapp.quizzine.features.auth.domain.repository.AuthenticationRepository
import com.qapp.quizzine.features.auth.presentation.viewmodels.LoginScreenViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val authModule = module {
    singleOf(::AuthenticationRemoteDataSourceImpl).bind<AuthenticationRemoteDataSource>()
    singleOf(::AuthenticationRepositoryImpl).bind<AuthenticationRepository>()
    viewModelOf(::LoginScreenViewModel)
}