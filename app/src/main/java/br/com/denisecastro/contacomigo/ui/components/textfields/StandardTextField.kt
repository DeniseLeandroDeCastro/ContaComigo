package br.com.denisecastro.contacomigo.ui.components.textfields

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import br.com.denisecastro.contacomigo.R
import br.com.denisecastro.contacomigo.ui.theme.ContaComigoTheme
import br.com.denisecastro.contacomigo.ui.theme.Spacing
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics

@Composable
fun StandardTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    isError: Boolean = false,
    errorMessage: String? = null,
    supportingText: String? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null
) {
    val message = if (isError) {
        errorMessage
    } else {
        supportingText
    }

    val labelColor = when {
        !enabled -> MaterialTheme.colorScheme.onSurface.copy(
            alpha = 0.38f
        )

        isError -> MaterialTheme.colorScheme.error

        else -> MaterialTheme.colorScheme.onSurface
    }

    Column {
        label?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.labelLarge,
                color = labelColor,
                modifier = Modifier.padding(
                    bottom = Spacing.Small
                )
            )
        }

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier.semantics {
                label?.let {
                    contentDescription = it
                }
            },
            enabled = enabled,
            readOnly = readOnly,
            isError = isError,
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            textStyle = MaterialTheme.typography.bodyLarge,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            placeholder = placeholder?.let {
                {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            },
            supportingText = message?.let {
                {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        )
    }
}

@Preview(
    name = "Light - Empty",
    showBackground = true
)
@Preview(
    name = "Dark - Empty",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun StandardTextFieldPreview() {
    ContaComigoTheme {
        StandardTextField(
            value = "",
            onValueChange = {},
            label = stringResource(R.string.field_full_name),
            placeholder = stringResource(
                R.string.placeholder_full_name
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(
    name = "Light - Filled",
    showBackground = true
)
@Preview(
    name = "Dark - Filled",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun StandardTextFieldFilledPreview() {
    ContaComigoTheme {
        StandardTextField(
            value = stringResource(R.string.preview_full_name),
            onValueChange = {},
            label = stringResource(R.string.field_full_name),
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
private fun StandardTextFieldDisabledPreview() {
    ContaComigoTheme {
        StandardTextField(
            value = stringResource(R.string.preview_full_name),
            onValueChange = {},
            label = stringResource(R.string.field_full_name),
            enabled = false,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(
    name = "Light - Error",
    showBackground = true
)
@Preview(
    name = "Dark - Error",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun StandardTextFieldErrorPreview() {
    ContaComigoTheme {
        StandardTextField(
            value = stringResource(R.string.preview_invalid_email),
            onValueChange = {},
            label = stringResource(R.string.field_email),
            isError = true,
            errorMessage = stringResource(
                R.string.error_invalid_email
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(
    name = "Light - Supporting Text",
    showBackground = true
)
@Preview(
    name = "Dark - Supporting Text",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun StandardTextFieldSupportingPreview() {
    ContaComigoTheme {
        StandardTextField(
            value = "",
            onValueChange = {},
            label = stringResource(R.string.field_email),
            placeholder = stringResource(
                R.string.placeholder_email
            ),
            supportingText = stringResource(
                R.string.supporting_email
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(
    name = "Light - Read Only",
    showBackground = true
)
@Preview(
    name = "Dark - Read Only",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun StandardTextFieldReadOnlyPreview() {
    ContaComigoTheme {
        StandardTextField(
            value = stringResource(R.string.preview_email),
            onValueChange = {},
            label = stringResource(R.string.field_email),
            readOnly = true,
            supportingText = stringResource(
                R.string.supporting_read_only
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}