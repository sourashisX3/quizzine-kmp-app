package com.qapp.quizzine.core.config.di

import com.qapp.quizzine.core.config.network.client.HttpClientFactory
import org.koin.core.module.Module
import org.koin.dsl.module

expect val platformModule: Module

/**
 * Core module for shared infrastructure components.
 */
val sharedModule = module {
    single { HttpClientFactory.create(get()) }
}