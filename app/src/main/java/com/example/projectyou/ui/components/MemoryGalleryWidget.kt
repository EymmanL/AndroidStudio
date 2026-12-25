package com.example.projectyou.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Collections
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import android.graphics.BitmapFactory
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable
import androidx.core.content.ContextCompat
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.projectyou.R
import com.example.projectyou.ui.theme.ChristmasCardSurface
import com.example.projectyou.ui.theme.ChristmasEmerald
import com.example.projectyou.ui.theme.ChristmasEmeraldDark
import com.example.projectyou.ui.theme.ChristmasGold
import com.example.projectyou.ui.theme.ChristmasGoldBright
import com.example.projectyou.ui.theme.ChristmasMidnightBlue
import com.example.projectyou.ui.theme.ChristmasRed
import com.example.projectyou.ui.theme.ChristmasRedDark
import com.example.projectyou.ui.theme.ChristmasSnowWhite
import com.example.projectyou.ui.theme.ChristmasTheme

data class MemoryItem(
    val id: Int,
    val title: String,
    val date: String,
    val tag: String,
    val caption: String,
    val story: String,
    val imageRes: Int,
    val gradientColors: List<Color>,
    var likedCount: Int = 12,
    var isLiked: Boolean = false
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MemoryGalleryWidget(
    modifier: Modifier = Modifier
) {
    val memoryList = remember {
        mutableStateListOf(
            MemoryItem(
                id = 1,
                title = "This content has been changed.",
                date = "Dec 31, 2025",
                tag = "This content has been changed.",
                caption = "This content has been changed.",
                story = "This content has been changed.",
                imageRes = R.drawable.memory_1,
                gradientColors = listOf(ChristmasRedDark, ChristmasRed, Color(0xFF701A75)),
                likedCount = 24,
                isLiked = true
            ),
            MemoryItem(
                id = 2,
                title = "This content has been changed.",
                date = "Jul 8, 2026",
                tag = "This content has been changed.",
                caption = "This content has been changed.",
                story = "This content has been changed.",
                imageRes = R.drawable.memory_2,
                gradientColors = listOf(Color(0xFFB45309), ChristmasGold, ChristmasEmeraldDark),
                likedCount = 18,
                isLiked = false
            ),
            MemoryItem(
                id = 3,
                title = "This content has been changed.",
                date = "Jan 1, 2026",
                tag = "This content has been changed.",
                caption = "This content has been changed.",
                story = "This content has been changed.",
                imageRes = R.drawable.memory_3,
                gradientColors = listOf(Color(0xFF4C1D95), Color(0xFF1E1B4B), ChristmasMidnightBlue),
                likedCount = 31,
                isLiked = true
            ),
            MemoryItem(
                id = 4,
                title = "This content has been changed.",
                date = "Oct 13, 2026",
                tag = "This content has been changed.",
                caption = "This content has been changed.",
                story = "This content has been changed.",
                imageRes = R.drawable.memory_4,
                gradientColors = listOf(ChristmasEmeraldDark, ChristmasEmerald, ChristmasGoldBright),
                likedCount = 45,
                isLiked = true
            )
        )
    }

    var selectedTag by remember { mutableStateOf("All") }
    var selectedMemoryForDialog by remember { mutableStateOf<MemoryItem?>(null) }

    val tags = listOf("All", "Happy Bonding ❤️", "Cozy Moments 🌌", "Romantic Night ☕", "Eroplano 🥺💪")

    val filteredMemories = remember(selectedTag, memoryList) {
        if (selectedTag == "All") {
            memoryList
        } else {
            memoryList.filter { it.tag == selectedTag }
        }
    }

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
                            imageVector = Icons.Rounded.Collections,
                            contentDescription = null,
                            tint = ChristmasGoldBright,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(22.dp)
                        )
                    }

                    Column {
                        Text(
                            text = "Romantic Memory Gallery",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = ChristmasSnowWhite
                        )
                        Text(
                            text = "Preserved Moments & Magical Memories",
                            style = MaterialTheme.typography.bodySmall,
                            color = ChristmasSnowWhite.copy(alpha = 0.6f)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ChristmasRed.copy(alpha = 0.2f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ChristmasRed.copy(alpha = 0.4f))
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
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "${memoryList.size} Memories",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = ChristmasSnowWhite
                        )
                    }
                }
            }

            // Featured Carousel Header Title
            Text(
                text = "✨ Featured Memories (Carousel)",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                ),
                color = ChristmasGoldBright
            )

            // Horizontal Carousel of Memory Cards
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(memoryList) { memory ->
                    CarouselMemoryCard(
                        memory = memory,
                        onClick = { selectedMemoryForDialog = memory }
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Filter Chips Section
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "📸 Memory Collection",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    ),
                    color = ChristmasGoldBright
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    tags.forEach { tag ->
                        val isSelected = selectedTag == tag
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedTag = tag },
                            label = {
                                Text(
                                    text = tag,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    )
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ChristmasGoldBright,
                                selectedLabelColor = ChristmasMidnightBlue,
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                labelColor = ChristmasSnowWhite
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = isSelected,
                                borderColor = ChristmasGold.copy(alpha = 0.4f),
                                selectedBorderColor = ChristmasGoldBright
                            )
                        )
                    }
                }
            }

            // Grid Layout (Display 2 columns of cards)
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                val chunkedMemories = filteredMemories.chunked(2)
                chunkedMemories.forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        rowItems.forEach { memory ->
                            GridMemoryCard(
                                memory = memory,
                                modifier = Modifier.weight(1f),
                                onClick = { selectedMemoryForDialog = memory }
                            )
                        }
                        if (rowItems.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }

    // Memory Detail Viewing Modal / Dialog
    selectedMemoryForDialog?.let { memory ->
        MemoryDetailDialog(
            memory = memory,
            onDismiss = { selectedMemoryForDialog = null },
            onToggleLike = { targetMemory ->
                val index = memoryList.indexOfFirst { it.id == targetMemory.id }
                if (index != -1) {
                    val current = memoryList[index]
                    val updatedIsLiked = !current.isLiked
                    val updatedCount = if (updatedIsLiked) current.likedCount + 1 else current.likedCount - 1
                    memoryList[index] = current.copy(
                        isLiked = updatedIsLiked,
                        likedCount = updatedCount
                    )
                    selectedMemoryForDialog = memoryList[index]
                }
            }
        )
    }
}

@Composable
fun CarouselMemoryCard(
    memory: MemoryItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(260.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = ChristmasMidnightBlue
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.5.dp,
            ChristmasGoldBright.copy(alpha = 0.6f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            MemoryImageBox(
                imageRes = memory.imageRes,
                gradientColors = memory.gradientColors,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = ChristmasEmerald.copy(alpha = 0.25f),
                    border = androidx.compose.foundation.BorderStroke(0.8.dp, ChristmasEmerald.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = memory.tag,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = ChristmasGoldBright,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CalendarToday,
                        contentDescription = null,
                        tint = ChristmasSnowWhite.copy(alpha = 0.6f),
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = memory.date,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = ChristmasSnowWhite.copy(alpha = 0.6f)
                    )
                }
            }

            Text(
                text = memory.title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = ChristmasSnowWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = memory.caption,
                style = MaterialTheme.typography.bodySmall,
                color = ChristmasSnowWhite.copy(alpha = 0.8f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun GridMemoryCard(
    memory: MemoryItem,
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
            1.dp,
            ChristmasGold.copy(alpha = 0.5f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MemoryImageBox(
                imageRes = memory.imageRes,
                gradientColors = memory.gradientColors,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = ChristmasRed.copy(alpha = 0.2f)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = ChristmasRed,
                        modifier = Modifier
                            .padding(4.dp)
                            .size(12.dp)
                    )
                }

                Text(
                    text = memory.date,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                    color = ChristmasSnowWhite.copy(alpha = 0.6f)
                )
            }

            Text(
                text = memory.title,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                ),
                color = ChristmasSnowWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = memory.caption,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                color = ChristmasSnowWhite.copy(alpha = 0.75f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun MemoryImageBox(
    imageRes: Int,
    gradientColors: List<Color>,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val infiniteTransition = rememberInfiniteTransition(label = "ImageGlow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "GlowAlpha"
    )

    val imageBitmap = remember(imageRes) {
        try {
            val drawable = ContextCompat.getDrawable(context, imageRes)
            if (drawable is BitmapDrawable) {
                drawable.bitmap.asImageBitmap()
            } else if (drawable != null) {
                val bitmap = Bitmap.createBitmap(
                    drawable.intrinsicWidth.coerceAtLeast(1),
                    drawable.intrinsicHeight.coerceAtLeast(1),
                    Bitmap.Config.ARGB_8888
                )
                val canvas = Canvas(bitmap)
                drawable.setBounds(0, 0, canvas.width, canvas.height)
                drawable.draw(canvas)
                bitmap.asImageBitmap()
            } else {
                BitmapFactory.decodeResource(context.resources, imageRes)?.asImageBitmap()
            }
        } catch (_: Exception) {
            try {
                BitmapFactory.decodeResource(context.resources, imageRes)?.asImageBitmap()
            } catch (_: Exception) {
                null
            }
        }
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(
                Brush.linearGradient(
                    colors = gradientColors
                )
            )
            .border(
                1.dp,
                ChristmasGoldBright.copy(alpha = 0.3f * glowAlpha),
                RoundedCornerShape(14.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        if (imageBitmap != null) {
            Image(
                bitmap = imageBitmap,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun MemoryDetailDialog(
    memory: MemoryItem,
    onDismiss: () -> Unit,
    onToggleLike: (MemoryItem) -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            shape = RoundedCornerShape(28.dp),
            color = ChristmasMidnightBlue,
            border = androidx.compose.foundation.BorderStroke(2.dp, ChristmasGoldBright),
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header with Close Button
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
                            color = ChristmasGold.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = ChristmasGoldBright,
                                modifier = Modifier
                                    .padding(6.dp)
                                    .size(18.dp)
                            )
                        }
                        Text(
                            text = memory.tag,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = ChristmasGoldBright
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

                // Enlarged Photo Container preserving aspect ratio & quality
                MemoryImageBox(
                    imageRes = memory.imageRes,
                    gradientColors = memory.gradientColors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )

                // Title & Date
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = memory.title,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = ChristmasSnowWhite
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CalendarToday,
                            contentDescription = null,
                            tint = ChristmasGoldBright,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Recorded on ${memory.date}",
                            style = MaterialTheme.typography.labelSmall,
                            color = ChristmasSnowWhite.copy(alpha = 0.7f)
                        )
                    }
                }

                // Romantic Caption Banner
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = androidx.compose.foundation.BorderStroke(1.dp, ChristmasGold.copy(alpha = 0.3f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = ChristmasRed,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = "\"${memory.caption}\"",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontStyle = FontStyle.Italic,
                                lineHeight = 20.sp
                            ),
                            color = ChristmasSnowWhite
                        )
                    }
                }

                // Full Story Text Section
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "📖 Memory Story",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = ChristmasGoldBright
                    )

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFF0F172A),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ChristmasGold.copy(alpha = 0.2f))
                    ) {
                        Text(
                            text = memory.story,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                lineHeight = 22.sp
                            ),
                            color = ChristmasSnowWhite.copy(alpha = 0.95f),
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                // Actions Footer
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = { onToggleLike(memory) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = if (memory.isLiked) ChristmasRed else ChristmasSnowWhite
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (memory.isLiked) ChristmasRed else ChristmasGold.copy(alpha = 0.5f)
                        )
                    ) {
                        Icon(
                            imageVector = if (memory.isLiked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                            contentDescription = null,
                            tint = if (memory.isLiked) ChristmasRed else ChristmasSnowWhite,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "${memory.likedCount} Loves")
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
fun MemoryGalleryWidgetPreview() {
    ChristmasTheme {
        MemoryGalleryWidget(modifier = Modifier.padding(16.dp))
    }
}
