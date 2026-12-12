package br.com.denisecastro.contacomigo.ui.components.buttons

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.denisecastro.contacomigo.R
import br.com.denisecastro.contacomigo.ui.theme.ContaComigoTheme

@Composable
fun OutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    val borderColor = if (enabled || isLoading) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
    }

    BaseButton(
        text = text,
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        isLoading = isLoading,
        leadingIcon = leadingIcon,
        containerColor = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.primary,
        disabledContainerColor = Color.Transparent,
        border = BorderStroke(
            width = 1.dp,
            color = borderColor
        )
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
private fun OutlinedButtonPreview() {
    ContaComigoTheme {
        OutlinedButton(
            text = stringResource(R.string.action_back),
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
private fun OutlinedButtonLoadingPreview() {
    ContaComigoTheme {
        OutlinedButton(
            text = stringResource(R.string.action_back),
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
private fun OutlinedButtonDisabledPreview() {
    ContaComigoTheme {
        OutlinedButton(
            text = stringResource(R.string.action_back),
            onClick = {},
            enabled = false,
            modifier = Modifier.fillMaxWidth()
        )
    }
}