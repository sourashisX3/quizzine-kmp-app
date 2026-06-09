package com.qapp.quizzine.core.shared.components.snackbar

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.qapp.quizzine.core.theme.StatusColors

@Composable
fun AppSnackbar(
    message: String,
    type: SnackbarType = SnackbarType.INFO,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    onDismiss: () -> Unit = {}
) {
    val containerColor: Color
    val contentColor: Color

    when (type) {
        SnackbarType.SUCCESS -> {
            containerColor = StatusColors.success
            contentColor = Color.White
        }
        SnackbarType.ERROR -> {
            containerColor = MaterialTheme.colorScheme.error
            contentColor = MaterialTheme.colorScheme.onError
        }
        SnackbarType.WARNING -> {
            containerColor = StatusColors.warning
            contentColor = Color(0xFF000000)
        }
        SnackbarType.INFO -> {
            containerColor = StatusColors.info
            contentColor = Color.White
        }
    }

    Snackbar(
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        action = {
            if (actionLabel != null) {
                TextButton(onClick = { onActionClick?.invoke() }) {
                    Text(text = actionLabel, color = contentColor)
                }
            }
        },
        dismissAction = {
            TextButton(onClick = onDismiss) {
                Text(text = "Dismiss", color = contentColor.copy(alpha = 0.8f))
            }
        }
    ) {
        Text(text = message)
    }
}
