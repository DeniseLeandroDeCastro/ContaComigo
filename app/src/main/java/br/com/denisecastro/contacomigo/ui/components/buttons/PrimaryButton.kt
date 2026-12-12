package br.com.denisecastro.contacomigo.ui.components.buttons

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.denisecastro.contacomigo.R
import br.com.denisecastro.contacomigo.ui.components.feedback.LoadingIndicator
import br.com.denisecastro.contacomigo.ui.theme.ContaComigoTheme
import br.com.denisecastro.contacomigo.ui.theme.Spacing

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    val loadingDescription = stringResource(R.string.loading)

    Button(
        onClick = onClick,
        modifier = modifier
            .heightIn(min = 52.dp)
            .semantics {
                if (isLoading) {
                    stateDescription = loadingDescription
                }
            },
        enabled = enabled && !isLoading,
        shape = MaterialTheme.shapes.medium,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            disabledContainerColor = if (isLoading) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
            },
            disabledContentColor = if (isLoading) {
                MaterialTheme.colorScheme.onPrimary
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            }
        )
    ) {
        if (isLoading) {
            LoadingIndicator()
        } else {
            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    Spacing.Small
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                leadingIcon?.invoke()

                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Preview(
    name = "Light - Normal",
    showBackground = true
)
@Preview(
    name = "Dark - Normal",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun PrimaryButtonPreview() {
    ContaComigoTheme {
        PrimaryButton(
            text = stringResource(R.string.action_continue),
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(
    name = "Light - Loading",
    showBackground = true
)
@Preview(
    name = "Dark - Loading",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun PrimaryButtonLoadingPreview() {
    ContaComigoTheme {
        PrimaryButton(
            text = stringResource(R.string.action_continue),
            onClick = {},
            isLoading = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(
    name = "Light - Disabled",
    showBackground = true
)
@Preview(
    name = "Dark - Disabled",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun PrimaryButtonDisabledPreview() {
    ContaComigoTheme {
        PrimaryButton(
            text = stringResource(R.string.action_continue),
            onClick = {},
            enabled = false,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

