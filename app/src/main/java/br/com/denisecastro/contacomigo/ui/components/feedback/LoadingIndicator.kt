package br.com.denisecastro.contacomigo.ui.components.feedback

import android.content.res.Configuration
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import br.com.denisecastro.contacomigo.ui.theme.ContaComigoTheme
import br.com.denisecastro.contacomigo.ui.theme.Spacing
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun LoadingIndicator(
    modifier: Modifier = Modifier,
    color: Color = LocalContentColor.current,
    dotSize: Dp = 8.dp
) {
    val transition = rememberInfiniteTransition(
        label = "LoadingTransition"
    )

    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1000,
                easing = LinearEasing
            )
        ),
        label = "LoadingProgress"
    )

    Row(
        modifier = modifier.height(dotSize * 2),
        horizontalArrangement = Arrangement.spacedBy(
            Spacing.ExtraSmall
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(3) { index ->
            Box(
                modifier = Modifier
                    .size(dotSize)
                    .graphicsLayer {
                        val phase = progress - index * 0.15f

                        val wave = sin(
                            phase * 2 * PI
                        ).toFloat().coerceAtLeast(0f)

                        translationY = -wave * size.height * 0.5f
                        alpha = 0.6f + wave * 0.4f
                    }
                    .background(
                        color = color,
                        shape = CircleShape
                    )
            )
        }
    }
}

@Preview(
    name = "Light",
    showBackground = true
)
@Preview(
    name = "Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun LoadingIndicatorPreview() {
    ContaComigoTheme {
        LoadingIndicator()
    }
}