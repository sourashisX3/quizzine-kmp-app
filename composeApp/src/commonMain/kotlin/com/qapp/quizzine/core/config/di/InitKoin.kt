package com.qapp.quizzine.core.config.di

import com.qapp.quizzine.features.auth.domain.di.authModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            sharedModule,
            platformModule,
            authModule
        )
    }
}