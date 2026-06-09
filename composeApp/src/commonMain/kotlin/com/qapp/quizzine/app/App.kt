package com.qapp.quizzine.app

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.qapp.quizzine.core.config.navigation.AppNavigation
import com.qapp.quizzine.core.shared.components.layout.ResponsiveLayout
import com.qapp.quizzine.core.shared.components.snackbar.AppSnackbarHost
import com.qapp.quizzine.core.shared.components.snackbar.SnackbarType
import com.qapp.quizzine.core.theme.AppTheme


@Composable
@Preview
fun App() {
    val snackbarHostState = remember { SnackbarHostState() }
    var currentSnackbarType by remember { mutableStateOf(SnackbarType.INFO) }

    AppTheme {
        AppSnackbarHost(
            snackbarHostState = snackbarHostState,
            snackbarType = currentSnackbarType,
            onSnackbarTypeChange = { currentSnackbarType = it }
        ) {
            ResponsiveLayout {
                AppNavigation()
            }
        }
    }
}

