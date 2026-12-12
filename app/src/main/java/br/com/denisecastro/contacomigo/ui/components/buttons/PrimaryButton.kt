package br.com.denisecastro.contacomigo.ui.components.buttons

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import br.com.denisecastro.contacomigo.R
import br.com.denisecastro.contacomigo.ui.theme.ContaComigoTheme

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    BaseButton(
        text = text,
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        isLoading = isLoading,
        leadingIcon = leadingIcon,
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary
    )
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