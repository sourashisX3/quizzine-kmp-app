package com.qapp.quizzine

import android.app.Application
import com.qapp.quizzine.core.config.di.initKoin
import org.koin.android.ext.koin.androidContext

class Quizzine: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@Quizzine)
        }
    }

}