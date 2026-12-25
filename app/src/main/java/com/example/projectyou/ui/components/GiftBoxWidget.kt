package com.example.projectyou.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.projectyou.ui.theme.ChristmasGold
import com.example.projectyou.ui.theme.ChristmasGoldBright
import com.example.projectyou.ui.theme.ChristmasMidnightBlue
import com.example.projectyou.ui.theme.ChristmasRed
import com.example.projectyou.ui.theme.ChristmasSnowWhite
import kotlinx.coroutines.delay

data class ChristmasGift(
    val id: Int,
    val title: String,
    val subtitle: String,
    val romanticMessage: String,
    val boxColor: Color,
    val ribbonColor: Color,
    val isUnlocked: Boolean = true,
    val isClaimed: Boolean = false
)

@Composable
fun GiftBoxItem(
    gift: ChristmasGift,
    onGiftClick: (ChristmasGift) -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "GiftPulse")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "GlowAlpha"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onGiftClick(gift) },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.5.dp,
            if (gift.isClaimed) ChristmasGoldBright else gift.ribbonColor.copy(alpha = glowAlpha)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(gift.boxColor, gift.boxColor.copy(alpha = 0.8f))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (gift.isClaimed) Icons.Rounded.CheckCircle else Icons.Rounded.CardGiftcard,
                    contentDescription = gift.title,
                    tint = gift.ribbonColor,
                    modifier = Modifier.size(30.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = gift.title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = ChristmasSnowWhite
                    )

                    if (gift.isClaimed) {
                        Surface(
                            shape = CircleShape,
                            color = ChristmasGold.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "CLAIMED",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = ChristmasGoldBright,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = gift.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = ChristmasSnowWhite.copy(alpha = 0.7f)
                )
            }

            Icon(
                imageVector = when {
                    gift.isClaimed -> Icons.Rounded.Favorite
                    gift.isUnlocked -> Icons.Rounded.LockOpen
                    else -> Icons.Rounded.Lock
                },
                contentDescription = null,
                tint = if (gift.isClaimed) ChristmasRed else ChristmasGoldBright,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun GiftUnwrapDialog(
    gift: ChristmasGift,
    onDismiss: () -> Unit,
    onClaimGift: (ChristmasGift) -> Unit
) {
    var isUnwrapped by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (isUnwrapped) 1.05f else 0.95f,
        animationSpec = tween(600, easing = FastOutSlowInEasing),
        label = "UnwrapScale"
    )

    LaunchedEffect(Unit) {
        delay(300)
        isUnwrapped = true
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .scale(scale),
            shape = RoundedCornerShape(28.dp),
            color = ChristmasMidnightBlue,
            border = androidx.compose.foundation.BorderStroke(2.dp, ChristmasGoldBright)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier.size(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.size(100.dp)) {
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    gift.ribbonColor.copy(alpha = 0.5f),
                                    Color.Transparent
                                ),
                                center = Offset(size.width / 2, size.height / 2),
                                radius = size.width / 2
                            )
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(gift.boxColor, gift.ribbonColor)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CardGiftcard,
                            contentDescription = null,
                            tint = ChristmasSnowWhite,
                            modifier = Modifier.size(42.dp)
                        )
                    }
                }

                Text(
                    text = gift.title,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = ChristmasGoldBright,
                    textAlign = TextAlign.Center
                )

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        ChristmasGold.copy(alpha = 0.3f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = ChristmasRed,
                            modifier = Modifier.size(28.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = gift.romanticMessage,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                lineHeight = 22.sp
                            ),
                            color = ChristmasSnowWhite,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = ChristmasSnowWhite
                        )
                    ) {
                        Text("Close")
                    }

                    Button(
                        onClick = {
                            onClaimGift(gift)
                            onDismiss()
                        },
                        modifier = Modifier
                            .weight(1.2f)
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ChristmasGoldBright,
                            contentColor = ChristmasMidnightBlue
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (gift.isClaimed) "Revealed ❤️" else "Claim Gift",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
