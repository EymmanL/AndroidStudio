package com.example.projectyou.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import kotlin.math.sin
import kotlin.random.Random

private data class Snowflake(
    var xPercent: Float,
    var y: Float,
    val radiusPx: Float,
    val speedPxPerSec: Float,
    val swayAmplitudePx: Float,
    val swayFrequency: Float,
    val phase: Float,
    val alpha: Float
)

@Composable
fun FallingSnowEffect(
    modifier: Modifier = Modifier,
    flakeCount: Int = 60,
    snowflakeColor: Color = Color.White
) {
    val density = LocalDensity.current

    val minRadiusPx = with(density) { 2.dp.toPx() }
    val maxRadiusPx = with(density) { 6.dp.toPx() }

    val snowflakes = remember(flakeCount) {
        List(flakeCount) {
            Snowflake(
                xPercent = Random.nextFloat(),
                y = Random.nextFloat() * 1200f,
                radiusPx = minRadiusPx + Random.nextFloat() * (maxRadiusPx - minRadiusPx),
                speedPxPerSec = 50f + Random.nextFloat() * 120f,
                swayAmplitudePx = 10f + Random.nextFloat() * 30f,
                swayFrequency = 1f + Random.nextFloat() * 2f,
                phase = Random.nextFloat() * 6.28f,
                alpha = 0.3f + Random.nextFloat() * 0.65f
            )
        }
    }

    var frameTimeNanos by remember { mutableLongStateOf(0L) }

    LaunchedEffect(Unit) {
        var lastTime = withFrameNanos { it }
        while (true) {
            val currentTime = withFrameNanos { it }
            val deltaSeconds = (currentTime - lastTime) / 1_000_000_000f
            lastTime = currentTime.coerceAtLeast(lastTime + 1L)

            frameTimeNanos = currentTime

            snowflakes.forEach { flake ->
                flake.y += flake.speedPxPerSec * deltaSeconds
            }
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height
        val timeSeconds = frameTimeNanos / 1_000_000_000f

        snowflakes.forEach { flake ->
            if (height > 0f && flake.y > height + flake.radiusPx * 2) {
                flake.y = -flake.radiusPx * 2
                flake.xPercent = Random.nextFloat()
            }

            val baseX = flake.xPercent * width
            val swayX = sin(timeSeconds * flake.swayFrequency + flake.phase) * flake.swayAmplitudePx
            val currentX = (baseX + swayX).coerceIn(0f, width)

            drawCircle(
                color = snowflakeColor.copy(alpha = flake.alpha),
                radius = flake.radiusPx,
                center = Offset(currentX, flake.y)
            )
        }
    }
}
