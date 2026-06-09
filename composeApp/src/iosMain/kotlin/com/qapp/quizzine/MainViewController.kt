package com.qapp.quizzine

import androidx.compose.ui.window.ComposeUIViewController
import com.qapp.quizzine.app.App
import com.qapp.quizzine.core.config.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }