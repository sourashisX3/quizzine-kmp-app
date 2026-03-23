package com.qapp.quizzine.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.qapp.quizzine.core.config.navigation.AppNavigation
import com.qapp.quizzine.core.shared.components.layout.ResponsiveLayout
import com.qapp.quizzine.core.theme.AppTheme


@Composable
@Preview
fun App() {
    AppTheme {
        ResponsiveLayout {
            AppNavigation()
        }
    }
}

