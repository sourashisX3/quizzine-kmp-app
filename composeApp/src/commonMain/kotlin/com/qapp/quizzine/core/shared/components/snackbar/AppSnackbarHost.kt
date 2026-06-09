package com.qapp.quizzine.core.shared.components.snackbar

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

val LocalSnackbarHostState = staticCompositionLocalOf { SnackbarHostState() }
val LocalSnackbarType = staticCompositionLocalOf { SnackbarType.INFO }
val LocalSetSnackbarType = staticCompositionLocalOf<(SnackbarType) -> Unit> { {} }

@Composable
fun AppSnackbarHost(
    snackbarHostState: SnackbarHostState,
    snackbarType: SnackbarType,
    onSnackbarTypeChange: (SnackbarType) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalSnackbarHostState provides snackbarHostState,
        LocalSnackbarType provides snackbarType,
        LocalSetSnackbarType provides onSnackbarTypeChange
    ) {
        Box(modifier = modifier) {
            content()
            SnackbarHost(
                modifier = Modifier.align(Alignment.BottomCenter),
                hostState = snackbarHostState
            ) { data ->
                AppSnackbar(
                    message = data.visuals.message,
                    type = snackbarType,
                    actionLabel = data.visuals.actionLabel,
                    onDismiss = { snackbarHostState.currentSnackbarData?.dismiss() }
                )
            }
        }
    }
}
