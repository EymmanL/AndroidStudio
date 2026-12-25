package com.example.projectyou.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Park
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.projectyou.ui.theme.ChristmasCardSurface
import com.example.projectyou.ui.theme.ChristmasEmerald
import com.example.projectyou.ui.theme.ChristmasEmeraldDark
import com.example.projectyou.ui.theme.ChristmasGold
import com.example.projectyou.ui.theme.ChristmasGoldBright
import com.example.projectyou.ui.theme.ChristmasMidnightBlue
import com.example.projectyou.ui.theme.ChristmasRed
import com.example.projectyou.ui.theme.ChristmasSnowWhite
import com.example.projectyou.ui.theme.ChristmasTheme
import kotlin.math.sin
import kotlin.random.Random

data class WishTagItem(
    val id: Int,
    val title: String,
    val wishText: String,
    val author: String,
    val date: String,
    val ornamentColor: Color,
    val xPosRatio: Float,
    val yPosRatio: Float,
    var likes: Int = 5
)

@Composable
fun WishingTreeWidget(
    modifier: Modifier = Modifier
) {
    val wishes = remember {
        mutableStateListOf(
            WishTagItem(
                id = 1,
                title = "This content has been changed.",
                wishText = "This content has been changed.",
                author = "This content has been changed.",
                date = "Dec 2023",
                ornamentColor = ChristmasGoldBright,
                xPosRatio = 0.42f,
                yPosRatio = 0.45f,
                likes = 14
            ),
            WishTagItem(
                id = 2,
                title = "This content has been changed.",
                wishText = "This content has been changed.",
                author = "This content has been changed.",
                date = "Dec 2023",
                ornamentColor = ChristmasRed,
                xPosRatio = 0.62f,
                yPosRatio = 0.58f,
                likes = 19
            ),
            WishTagItem(
                id = 3,
                title = "This content has been changed.",
                wishText = "This content has been changed.",
                author = "This content has been changed.",
                date = "Dec 2023",
                ornamentColor = ChristmasEmerald,
                xPosRatio = 0.35f,
                yPosRatio = 0.72f,
                likes = 22
            )
        )
    }

    var showAddWishDialog by remember { mutableStateOf(false) }
    var selectedWishForDetail by remember { mutableStateOf<WishTagItem?>(null) }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = ChristmasCardSurface
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.5.dp,
            ChristmasGold.copy(alpha = 0.4f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = ChristmasGoldBright.copy(alpha = 0.2f)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Park,
                            contentDescription = null,
                            tint = ChristmasGoldBright,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(22.dp)
                        )
                    }

                    Column {
                        Text(
                            text = "Interactive Wishing Tree",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = ChristmasSnowWhite
                        )
                        Text(
                            text = "Hanging Romantic Wish Ornaments",
                            style = MaterialTheme.typography.bodySmall,
                            color = ChristmasSnowWhite.copy(alpha = 0.6f)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ChristmasEmerald.copy(alpha = 0.2f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ChristmasEmerald.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = ChristmasGoldBright,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "${wishes.size} Wishes",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = ChristmasSnowWhite
                        )
                    }
                }
            }

            // Interactive Tree Canvas Display
            WishingTreeCanvasDisplay(
                wishes = wishes,
                onWishTagClick = { clickedWish ->
                    selectedWishForDetail = clickedWish
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
            )

            // Add Your Wish Button
            Button(
                onClick = { showAddWishDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ChristmasGoldBright,
                    contentColor = ChristmasMidnightBlue
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "+ ADD YOUR ROMANTIC WISH",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.5.sp
                    )
                )
            }

            // Hanging Wishes Cards List
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "✨ Hanging Wish Tags (Tap to View)",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    ),
                    color = ChristmasGoldBright
                )

                wishes.forEach { wish ->
                    WishTagCardItem(
                        wish = wish,
                        onClick = { selectedWishForDetail = wish }
                    )
                }
            }
        }
    }

    // Add Wish Dialog
    if (showAddWishDialog) {
        AddWishDialog(
            onDismiss = { showAddWishDialog = false },
            onAddWish = { title, wishText, author, color ->
                val newId = (wishes.maxOfOrNull { it.id } ?: 0) + 1

                // Distribute ornament position nicely on tree canvas
                val randomX = 0.28f + Random.nextFloat() * 0.44f
                val randomY = 0.38f + Random.nextFloat() * 0.38f

                wishes.add(
                    WishTagItem(
                        id = newId,
                        title = if (title.isBlank()) "Wish #${newId}: Romantic Dream" else title,
                        wishText = wishText,
                        author = if (author.isBlank()) "By: You ❤️" else "By: $author",
                        date = "Dec 2023",
                        ornamentColor = color,
                        xPosRatio = randomX,
                        yPosRatio = randomY,
                        likes = 1
                    )
                )
                showAddWishDialog = false
            }
        )
    }

    // Wish Detail View Dialog
    selectedWishForDetail?.let { wish ->
        WishDetailDialog(
            wish = wish,
            onDismiss = { selectedWishForDetail = null },
            onLikeWish = { targetWish ->
                val index = wishes.indexOfFirst { it.id == targetWish.id }
                if (index != -1) {
                    wishes[index] = wishes[index].copy(likes = wishes[index].likes + 1)
                    selectedWishForDetail = wishes[index]
                }
            }
        )
    }
}

@Composable
fun WishingTreeCanvasDisplay(
    wishes: List<WishTagItem>,
    onWishTagClick: (WishTagItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "TreePulse")

    val pulseGlow by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "PulseGlow"
    )

    val swayTime by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 6.28f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "SwayTime"
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        ChristmasMidnightBlue,
                        Color(0xFF0F172A),
                        ChristmasCardSurface
                    )
                )
            )
            .border(
                1.5.dp,
                Brush.verticalGradient(
                    colors = listOf(ChristmasGoldBright, ChristmasEmerald.copy(alpha = 0.5f))
                ),
                RoundedCornerShape(20.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // Trunk
            val trunkWidth = 32.dp.toPx()
            val trunkHeight = 30.dp.toPx()
            val trunkLeft = (width - trunkWidth) / 2
            val trunkTop = height - trunkHeight - 12.dp.toPx()

            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF5C3A21), Color(0xFF3B200E))
                ),
                topLeft = Offset(trunkLeft, trunkTop),
                size = androidx.compose.ui.geometry.Size(trunkWidth, trunkHeight)
            )

            val treeBaseY = trunkTop + 2.dp.toPx()
            val topApexY = 32.dp.toPx()

            // Tree Tiers
            val tier3 = Path().apply {
                moveTo(width * 0.12f, treeBaseY)
                lineTo(width * 0.50f, height * 0.50f)
                lineTo(width * 0.88f, treeBaseY)
                close()
            }
            drawPath(
                path = tier3,
                brush = Brush.verticalGradient(
                    colors = listOf(ChristmasEmerald, ChristmasEmeraldDark)
                )
            )

            val tier2 = Path().apply {
                moveTo(width * 0.22f, height * 0.65f)
                lineTo(width * 0.50f, height * 0.30f)
                lineTo(width * 0.78f, height * 0.65f)
                close()
            }
            drawPath(
                path = tier2,
                brush = Brush.verticalGradient(
                    colors = listOf(ChristmasEmerald.copy(alpha = 0.95f), ChristmasEmeraldDark)
                )
            )

            val tier1 = Path().apply {
                moveTo(width * 0.32f, height * 0.42f)
                lineTo(width * 0.50f, topApexY)
                lineTo(width * 0.68f, height * 0.42f)
                close()
            }
            drawPath(
                path = tier1,
                brush = Brush.verticalGradient(
                    colors = listOf(ChristmasEmerald, ChristmasEmeraldDark)
                )
            )

            // Top Star Glow
            val starCenterY = topApexY - 4.dp.toPx()
            val starCenterX = width * 0.5f

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        ChristmasGoldBright.copy(alpha = 0.8f * pulseGlow),
                        ChristmasGold.copy(alpha = 0.3f * pulseGlow),
                        Color.Transparent
                    ),
                    center = Offset(starCenterX, starCenterY),
                    radius = 36.dp.toPx()
                ),
                radius = 36.dp.toPx(),
                center = Offset(starCenterX, starCenterY)
            )

            // Render hanging ornament strings and glowing bulbs for each wish
            wishes.forEachIndexed { index, wish ->
                val baseOX = width * wish.xPosRatio
                val baseOY = height * wish.yPosRatio

                val swayOffset = sin(swayTime + index * 1.3f) * 4.dp.toPx()
                val ornamentX = baseOX + swayOffset
                val ornamentY = baseOY

                val anchorY = (ornamentY - 24.dp.toPx()).coerceAtLeast(topApexY + 10.dp.toPx())

                // Draw Hanging String
                drawLine(
                    color = ChristmasGoldBright.copy(alpha = 0.7f),
                    start = Offset(ornamentX, anchorY),
                    end = Offset(ornamentX, ornamentY),
                    strokeWidth = 1.2.dp.toPx()
                )

                // Outer Glow
                drawCircle(
                    color = wish.ornamentColor.copy(alpha = 0.35f * pulseGlow),
                    radius = 16.dp.toPx(),
                    center = Offset(ornamentX, ornamentY)
                )

                // Ornament Bulb
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            wish.ornamentColor,
                            wish.ornamentColor.copy(alpha = 0.7f)
                        ),
                        center = Offset(ornamentX - 2.dp.toPx(), ornamentY - 2.dp.toPx()),
                        radius = 10.dp.toPx()
                    ),
                    radius = 10.dp.toPx(),
                    center = Offset(ornamentX, ornamentY)
                )

                // Golden Ring around ornament
                drawCircle(
                    color = ChristmasGoldBright,
                    radius = 10.dp.toPx(),
                    center = Offset(ornamentX, ornamentY),
                    style = Stroke(width = 1.dp.toPx())
                )
            }
        }

        // Star Icon at top
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = "Glowing Tree Apex Star",
                tint = ChristmasGoldBright,
                modifier = Modifier.size(32.dp)
            )
        }

        // Overlay Wish Badges on Canvas for Touch Interaction
        wishes.forEachIndexed { index, wish ->
            val swayOffsetDp = (sin(swayTime + index * 1.3f) * 4).dp
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        start = (wish.xPosRatio * 260).dp + swayOffsetDp,
                        top = (wish.yPosRatio * 220).dp
                    )
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.Transparent,
                    modifier = Modifier
                        .size(36.dp)
                        .clickable { onWishTagClick(wish) }
                ) {}
            }
        }
    }
}

@Composable
fun WishTagCardItem(
    wish: WishTagItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = ChristmasMidnightBlue
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.5.dp,
            wish.ornamentColor.copy(alpha = 0.6f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Glowing Ornament Badge
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(wish.ornamentColor, wish.ornamentColor.copy(alpha = 0.6f))
                        )
                    )
                    .border(1.5.dp, ChristmasGoldBright, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = ChristmasSnowWhite,
                    modifier = Modifier.size(22.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = wish.title,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        ),
                        color = ChristmasSnowWhite,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = ChristmasGold.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = wish.author,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = ChristmasGoldBright,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Text(
                    text = wish.wishText,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                    color = ChristmasSnowWhite.copy(alpha = 0.8f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Surface(
                shape = CircleShape,
                color = ChristmasRed.copy(alpha = 0.2f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = ChristmasRed,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = "${wish.likes}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = ChristmasSnowWhite
                    )
                }
            }
        }
    }
}

@Composable
fun AddWishDialog(
    onDismiss: () -> Unit,
    onAddWish: (title: String, wishText: String, author: String, color: Color) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var wishText by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }
    var selectedColor by remember { mutableStateOf(ChristmasGoldBright) }

    val colorOptions = listOf(
        ChristmasGoldBright to "Golden",
        ChristmasRed to "Ruby",
        ChristmasEmerald to "Emerald",
        Color(0xFF38BDF8) to "Sapphire"
    )

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            shape = RoundedCornerShape(26.dp),
            color = ChristmasMidnightBlue,
            border = androidx.compose.foundation.BorderStroke(2.dp, ChristmasGoldBright),
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Dialog Title
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = ChristmasGold.copy(alpha = 0.25f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = null,
                                tint = ChristmasGoldBright,
                                modifier = Modifier
                                    .padding(6.dp)
                                    .size(20.dp)
                            )
                        }

                        Text(
                            text = "Hang A New Wish Tag",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = ChristmasSnowWhite
                        )
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Close",
                            tint = ChristmasSnowWhite
                        )
                    }
                }

                Text(
                    text = "Write your heartfelt romantic wish and hang it as a glowing ornament on our Christmas Wishing Tree!",
                    style = MaterialTheme.typography.bodySmall,
                    color = ChristmasSnowWhite.copy(alpha = 0.75f)
                )

                // Input Title
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Wish Title (e.g. Wish #4: Night Walks)") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ChristmasGoldBright,
                        unfocusedBorderColor = ChristmasGold.copy(alpha = 0.4f),
                        focusedLabelColor = ChristmasGoldBright,
                        unfocusedLabelColor = ChristmasSnowWhite.copy(alpha = 0.6f),
                        focusedTextColor = ChristmasSnowWhite,
                        unfocusedTextColor = ChristmasSnowWhite
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                // Input Wish Text
                OutlinedTextField(
                    value = wishText,
                    onValueChange = { wishText = it },
                    label = { Text("Your Heart's Wish...") },
                    minLines = 3,
                    maxLines = 4,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ChristmasGoldBright,
                        unfocusedBorderColor = ChristmasGold.copy(alpha = 0.4f),
                        focusedLabelColor = ChristmasGoldBright,
                        unfocusedLabelColor = ChristmasSnowWhite.copy(alpha = 0.6f),
                        focusedTextColor = ChristmasSnowWhite,
                        unfocusedTextColor = ChristmasSnowWhite
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                // Input Author
                OutlinedTextField(
                    value = author,
                    onValueChange = { author = it },
                    label = { Text("Your Name / Sign-off (e.g. My Love ❤️)") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ChristmasGoldBright,
                        unfocusedBorderColor = ChristmasGold.copy(alpha = 0.4f),
                        focusedLabelColor = ChristmasGoldBright,
                        unfocusedLabelColor = ChristmasSnowWhite.copy(alpha = 0.6f),
                        focusedTextColor = ChristmasSnowWhite,
                        unfocusedTextColor = ChristmasSnowWhite
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                // Ornament Tag Color Selector
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Ornament Color:",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = ChristmasGoldBright
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        colorOptions.forEach { (color, name) ->
                            val isSelected = selectedColor == color
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.clickable { selectedColor = color }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                        .border(
                                            if (isSelected) 2.5.dp else 1.dp,
                                            if (isSelected) ChristmasSnowWhite else ChristmasGold.copy(alpha = 0.4f),
                                            CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Rounded.Star,
                                            contentDescription = null,
                                            tint = ChristmasMidnightBlue,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = name,
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                                    color = if (isSelected) ChristmasGoldBright else ChristmasSnowWhite.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                }

                // Submit Action Button
                Button(
                    onClick = {
                        if (wishText.isNotBlank()) {
                            onAddWish(title, wishText, author, selectedColor)
                        }
                    },
                    enabled = wishText.isNotBlank(),
                    modifier = Modifier
                        .fillMaxWidth()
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
                        text = "Hang Wish On Tree ⭐",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun WishDetailDialog(
    wish: WishTagItem,
    onDismiss: () -> Unit,
    onLikeWish: (WishTagItem) -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            shape = RoundedCornerShape(26.dp),
            color = ChristmasMidnightBlue,
            border = androidx.compose.foundation.BorderStroke(2.dp, wish.ornamentColor),
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Top Ornament Icon
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(wish.ornamentColor, wish.ornamentColor.copy(alpha = 0.6f))
                            )
                        )
                        .border(2.dp, ChristmasGoldBright, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = ChristmasSnowWhite,
                        modifier = Modifier.size(34.dp)
                    )
                }

                Text(
                    text = wish.title,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    ),
                    color = ChristmasSnowWhite
                )

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = androidx.compose.foundation.BorderStroke(1.dp, ChristmasGold.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "\"${wish.wishText}\"",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                lineHeight = 22.sp,
                                textAlign = TextAlign.Center
                            ),
                            color = ChristmasSnowWhite
                        )

                        Text(
                            text = "— ${wish.author}",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = ChristmasGoldBright
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { onLikeWish(wish) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = ChristmasRed
                        ),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ChristmasRed)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = ChristmasRed,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "${wish.likes} Loves")
                    }

                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ChristmasGoldBright,
                            contentColor = ChristmasMidnightBlue
                        )
                    ) {
                        Text(
                            text = "Close",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun WishingTreeWidgetPreview() {
    ChristmasTheme {
        WishingTreeWidget(modifier = Modifier.padding(16.dp))
    }
}
