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
fun SecondaryButton(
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
        containerColor = MaterialTheme.colorScheme.secondary,
        contentColor = MaterialTheme.colorScheme.onSecondary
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
private fun SecondaryButtonPreview() {
    ContaComigoTheme {
        SecondaryButton(
            text = stringResource(R.string.action_view_details),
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
private fun SecondaryButtonLoadingPreview() {
    ContaComigoTheme {
        SecondaryButton(
            text = stringResource(R.string.action_view_details),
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
private fun SecondaryButtonDisabledPreview() {
    ContaComigoTheme {
        SecondaryButton(
            text = stringResource(R.string.action_view_details),
            onClick = {},
            enabled = false,
            modifier = Modifier.fillMaxWidth()
        )
    }
}