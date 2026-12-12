package br.com.denisecastro.contacomigo.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class SemanticColors(
    val success: Color,
    val warning: Color,
    val info: Color
)

internal val LightSemanticColors = SemanticColors(
    success = LightSuccess,
    warning = LightWarning,
    info = LightInfo
)

internal val DarkSemanticColors = SemanticColors(
    success = DarkSuccess,
    warning = DarkWarning,
    info = DarkInfo
)

internal val LocalSemanticColors = staticCompositionLocalOf {
    LightSemanticColors
}

val MaterialTheme.semanticColors: SemanticColors
    @Composable
    get() = LocalSemanticColors.current