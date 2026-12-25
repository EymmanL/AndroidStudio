package com.example.projectyou.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectyou.ui.theme.ChristmasEmerald
import com.example.projectyou.ui.theme.ChristmasEmeraldDark
import com.example.projectyou.ui.theme.ChristmasGold
import com.example.projectyou.ui.theme.ChristmasGoldBright
import com.example.projectyou.ui.theme.ChristmasRed
import com.example.projectyou.ui.theme.ChristmasRedDark
import com.example.projectyou.ui.theme.ChristmasSnowWhite
import com.example.projectyou.ui.theme.ChristmasTheme
import kotlin.math.sin

private data class FairyLight(
    val xRatio: Float,
    val yRatio: Float,
    val baseColor: Color,
    val phaseOffset: Float
)

@Composable
fun ChristmasTreeWidget(
    modifier: Modifier = Modifier
) {
    val gifts = remember {
        mutableStateListOf(
            ChristmasGift(
                id = 1,
                title = "Gift #1: Open Heart",
                subtitle = "Tap to see romantic message",
                romanticMessage = "This content has been changed.",
                boxColor = ChristmasRed,
                ribbonColor = ChristmasGoldBright,
                isUnlocked = true,
                isClaimed = false
            ),
            ChristmasGift(
                id = 2,
                title = "Gift #2: Christmas Coupon",
                subtitle = "Tap to unwrap special reward",
                romanticMessage = "This content has been changed.",
                boxColor = ChristmasEmerald,
                ribbonColor = ChristmasSnowWhite,
                isUnlocked = true,
                isClaimed = false
            ),
            ChristmasGift(
                id = 3,
                title = "Gift #3: Christmas Wish",
                subtitle = "Tap to unwrap secret wish",
                romanticMessage = "This content has been changed.",
                boxColor = ChristmasGold,
                ribbonColor = ChristmasRedDark,
                isUnlocked = true,
                isClaimed = false
            )
        )
    }

    var selectedGiftForDialog by remember { mutableStateOf<ChristmasGift?>(null) }

    val infiniteTransition = rememberInfiniteTransition(label = "TreeAnimations")

    val starGlowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "StarGlow"
    )

    val starScale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "StarScale"
    )

    val fairyLightTime by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 6.28f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "FairyLightTime"
    )

    val fairyLights = remember {
        listOf(
            FairyLight(0.5f, 0.22f, ChristmasGoldBright, 0f),
            FairyLight(0.42f, 0.35f, ChristmasRed, 1.2f),
            FairyLight(0.58f, 0.38f, Color(0xFF38BDF8), 2.5f),
            FairyLight(0.36f, 0.48f, ChristmasGoldBright, 0.7f),
            FairyLight(0.50f, 0.52f, ChristmasRed, 3.1f),
            FairyLight(0.64f, 0.50f, Color(0xFFF472B6), 1.8f),
            FairyLight(0.28f, 0.65f, Color(0xFF34D399), 0.4f),
            FairyLight(0.42f, 0.68f, ChristmasGoldBright, 2.2f),
            FairyLight(0.58f, 0.67f, ChristmasRed, 4.0f),
            FairyLight(0.72f, 0.66f, Color(0xFF38BDF8), 1.1f),
            FairyLight(0.22f, 0.82f, ChristmasRed, 3.5f),
            FairyLight(0.38f, 0.84f, Color(0xFFF472B6), 0.9f),
            FairyLight(0.52f, 0.85f, ChristmasGoldBright, 2.8f),
            FairyLight(0.68f, 0.83f, Color(0xFF34D399), 1.6f),
            FairyLight(0.78f, 0.81f, ChristmasRed, 4.8f)
        )
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = ChristmasGoldBright,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = "Enchanted Christmas Tree",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = ChristmasSnowWhite
                    )
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ChristmasEmerald.copy(alpha = 0.2f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        ChristmasEmerald.copy(alpha = 0.5f)
                    )
                ) {
                    Text(
                        text = "${gifts.count { it.isClaimed }}/${gifts.size} Unlocked",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = ChristmasGoldBright,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxWidth().height(260.dp)) {
                    val width = size.width
                    val height = size.height

                    val trunkWidth = 36.dp.toPx()
                    val trunkHeight = 34.dp.toPx()
                    val trunkLeft = (width - trunkWidth) / 2
                    val trunkTop = height - trunkHeight - 10.dp.toPx()

                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFF5C3A21), Color(0xFF3D2312))
                        ),
                        topLeft = Offset(trunkLeft, trunkTop),
                        size = androidx.compose.ui.geometry.Size(trunkWidth, trunkHeight)
                    )

                    val treeBaseY = trunkTop + 4.dp.toPx()
                    val topApexY = 40.dp.toPx()

                    val t3Path = Path().apply {
                        moveTo(width * 0.15f, treeBaseY)
                        lineTo(width * 0.50f, height * 0.52f)
                        lineTo(width * 0.85f, treeBaseY)
                        close()
                    }
                    drawPath(
                        path = t3Path,
                        brush = Brush.verticalGradient(
                            colors = listOf(ChristmasEmerald, ChristmasEmeraldDark)
                        )
                    )

                    val t2Path = Path().apply {
                        moveTo(width * 0.25f, height * 0.65f)
                        lineTo(width * 0.50f, height * 0.32f)
                        lineTo(width * 0.75f, height * 0.65f)
                        close()
                    }
                    drawPath(
                        path = t2Path,
                        brush = Brush.verticalGradient(
                            colors = listOf(ChristmasEmerald.copy(alpha = 0.95f), ChristmasEmeraldDark)
                        )
                    )

                    val t1Path = Path().apply {
                        moveTo(width * 0.34f, height * 0.44f)
                        lineTo(width * 0.50f, topApexY)
                        lineTo(width * 0.66f, height * 0.44f)
                        close()
                    }
                    drawPath(
                        path = t1Path,
                        brush = Brush.verticalGradient(
                            colors = listOf(ChristmasEmerald, ChristmasEmeraldDark)
                        )
                    )

                    fairyLights.forEach { light ->
                        val lightX = width * light.xRatio
                        val lightY = height * light.yRatio

                        val flicker = (sin((fairyLightTime + light.phaseOffset).toDouble()) + 1.0) / 2.0
                        val alpha = (0.4 + 0.6 * flicker).toFloat()
                        val radius = 4.dp.toPx() + 2.dp.toPx() * flicker.toFloat()

                        drawCircle(
                            color = light.baseColor.copy(alpha = alpha * 0.4f),
                            radius = radius * 2f,
                            center = Offset(lightX, lightY)
                        )
                        drawCircle(
                            color = light.baseColor.copy(alpha = alpha),
                            radius = radius,
                            center = Offset(lightX, lightY)
                        )
                    }

                    val starCenterY = topApexY - 6.dp.toPx()
                    val starCenterX = width * 0.5f

                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                ChristmasGoldBright.copy(alpha = 0.8f * starGlowAlpha),
                                ChristmasGold.copy(alpha = 0.3f * starGlowAlpha),
                                Color.Transparent
                            ),
                            center = Offset(starCenterX, starCenterY),
                            radius = 32.dp.toPx()
                        ),
                        radius = 32.dp.toPx(),
                        center = Offset(starCenterX, starCenterY)
                    )
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = "Glowing Star",
                        tint = ChristmasGoldBright,
                        modifier = Modifier
                            .size((34 * starScale).dp)
                    )
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "🎁 Christmas Gift Boxes (Tap to Unwrap)",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    ),
                    color = ChristmasGoldBright
                )

                gifts.forEach { gift ->
                    GiftBoxItem(
                        gift = gift,
                        onGiftClick = { clickedGift ->
                            selectedGiftForDialog = clickedGift
                        }
                    )
                }
            }
        }
    }

    selectedGiftForDialog?.let { gift ->
        GiftUnwrapDialog(
            gift = gift,
            onDismiss = { selectedGiftForDialog = null },
            onClaimGift = { claimedGift ->
                val index = gifts.indexOfFirst { it.id == claimedGift.id }
                if (index != -1) {
                    gifts[index] = gifts[index].copy(isClaimed = true)
                }
            }
        )
    }
}

@Preview
@Composable
fun ChristmasTreeWidgetPreview() {
    ChristmasTheme {
        ChristmasTreeWidget(modifier = Modifier.padding(16.dp))
    }
}
