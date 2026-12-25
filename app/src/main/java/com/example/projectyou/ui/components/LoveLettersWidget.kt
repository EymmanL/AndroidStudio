package com.example.projectyou.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Drafts
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.MarkEmailRead
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectyou.ui.theme.ChristmasCardSurface
import com.example.projectyou.ui.theme.ChristmasEmerald
import com.example.projectyou.ui.theme.ChristmasGold
import com.example.projectyou.ui.theme.ChristmasGoldBright
import com.example.projectyou.ui.theme.ChristmasMidnightBlue
import com.example.projectyou.ui.theme.ChristmasRed
import com.example.projectyou.ui.theme.ChristmasSnowWhite
import com.example.projectyou.ui.theme.ChristmasTheme

data class LoveLetterItem(
    val id: Int,
    val title: String,
    val sender: String,
    val recipient: String,
    val date: String,
    val previewText: String,
    val fullText: String,
    var isExpanded: Boolean = false,
    var isFavorite: Boolean = false,
    val waxSealColor: Color = ChristmasRed
)

@Composable
fun LoveLettersWidget(
    modifier: Modifier = Modifier
) {
    val letters = remember {
        mutableStateListOf(
            LoveLetterItem(
                id = 1,
                title = "This content has been changed.",
                sender = "This content has been changed.",
                recipient = "This content has been changed.",
                date = "Dec 25",
                previewText = "This content has been changed.",
                fullText = "This content has been changed.",
                isExpanded = false,
                isFavorite = true,
                waxSealColor = ChristmasRed
            ),
            LoveLetterItem(
                id = 2,
                title = "This content has been changed.",
                sender = "This content has been changed.",
                recipient = "This content has been changed.",
                date = "Dec 25",
                previewText = "This content has been changed.",
                fullText = "This content has been changed.",
                isExpanded = false,
                isFavorite = false,
                waxSealColor = ChristmasGold
            ),
            LoveLetterItem(
                id = 3,
                title = "This content has been changed.",
                sender = "This content has been changed.",
                recipient = "This content has been changed.",
                date = "Dec 25",
                previewText = "This content has been changed.",
                fullText = "This content has been changed.",
                isExpanded = false,
                isFavorite = true,
                waxSealColor = ChristmasEmerald
            )
        )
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
                        color = ChristmasRed.copy(alpha = 0.2f)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Mail,
                            contentDescription = null,
                            tint = ChristmasRed,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(22.dp)
                        )
                    }

                    Column {
                        Text(
                            text = "Love Letters Reader",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = ChristmasSnowWhite
                        )
                        Text(
                            text = "Heart-felt Parchment Notes & Sealed Promises",
                            style = MaterialTheme.typography.bodySmall,
                            color = ChristmasSnowWhite.copy(alpha = 0.6f)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ChristmasGoldBright.copy(alpha = 0.2f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ChristmasGold.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = "${letters.size} Letters",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = ChristmasGoldBright,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            // Letters List
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                letters.forEachIndexed { index, letter ->
                    LoveLetterEnvelopeItem(
                        letter = letter,
                        onToggleExpand = {
                            letters[index] = letters[index].copy(isExpanded = !letter.isExpanded)
                        },
                        onToggleFavorite = {
                            letters[index] = letters[index].copy(isFavorite = !letter.isFavorite)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun LoveLetterEnvelopeItem(
    letter: LoveLetterItem,
    onToggleExpand: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = tween(400, easing = FastOutSlowInEasing)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = ChristmasMidnightBlue
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.5.dp,
            if (letter.isExpanded) ChristmasGoldBright else ChristmasGold.copy(alpha = 0.4f)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (letter.isExpanded) 10.dp else 4.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onToggleExpand() }
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Envelope Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Wax Seal Badge
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(letter.waxSealColor, letter.waxSealColor.copy(alpha = 0.7f))
                                )
                            )
                            .border(1.5.dp, ChristmasGoldBright, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = "Wax Seal",
                            tint = ChristmasSnowWhite,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Column {
                        Text(
                            text = letter.title,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            ),
                            color = ChristmasSnowWhite
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = letter.recipient,
                                style = MaterialTheme.typography.labelSmall,
                                color = ChristmasGoldBright
                            )
                            Text(
                                text = "•",
                                style = MaterialTheme.typography.labelSmall,
                                color = ChristmasSnowWhite.copy(alpha = 0.4f)
                            )
                            Text(
                                text = letter.date,
                                style = MaterialTheme.typography.labelSmall,
                                color = ChristmasSnowWhite.copy(alpha = 0.6f)
                            )
                        }
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = if (letter.isFavorite) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = "Favorite",
                            tint = if (letter.isFavorite) ChristmasGoldBright else ChristmasSnowWhite.copy(alpha = 0.5f),
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Icon(
                        imageVector = if (letter.isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = if (letter.isExpanded) "Collapse" else "Expand",
                        tint = ChristmasGoldBright,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            // Preview text (shown when collapsed)
            if (!letter.isExpanded) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Drafts,
                        contentDescription = null,
                        tint = ChristmasGoldBright.copy(alpha = 0.7f),
                        modifier = Modifier.size(16.dp)
                    )

                    Text(
                        text = letter.previewText,
                        style = MaterialTheme.typography.bodySmall,
                        color = ChristmasSnowWhite.copy(alpha = 0.75f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Text(
                    text = "✉️ Tap to open envelope and read letter",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Medium,
                        fontSize = 11.sp
                    ),
                    color = ChristmasGoldBright.copy(alpha = 0.8f)
                )
            }

            // Expanded Letter Content (Parchment look & cozy warm text)
            AnimatedVisibility(
                visible = letter.isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Open Envelope Banner
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = ChristmasGold.copy(alpha = 0.15f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ChristmasGold.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MarkEmailRead,
                                    contentDescription = null,
                                    tint = ChristmasGoldBright,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = letter.sender,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = ChristmasGoldBright
                                )
                            }

                            Text(
                                text = "ENVELOPE OPENED 💌",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                color = ChristmasSnowWhite.copy(alpha = 0.7f)
                            )
                        }
                    }

                    // Parchment Paper Container
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0xFF231B10),
                                        Color(0xFF1A130B),
                                        ChristmasMidnightBlue
                                    )
                                )
                            )
                            .border(
                                1.5.dp,
                                Brush.verticalGradient(
                                    colors = listOf(ChristmasGoldBright, ChristmasGold.copy(alpha = 0.3f))
                                ),
                                RoundedCornerShape(16.dp)
                            )
                            .padding(18.dp)
                    ) {
                        // Decorative parchment lines background
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val height = size.height
                            val width = size.width
                            var y = 30.dp.toPx()
                            while (y < height) {
                                drawLine(
                                    color = ChristmasGold.copy(alpha = 0.05f),
                                    start = Offset(0f, y),
                                    end = Offset(width, y),
                                    strokeWidth = 1.dp.toPx()
                                )
                                y += 24.dp.toPx()
                            }
                        }

                        Column(
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = letter.fullText,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontSize = 14.sp,
                                    lineHeight = 24.sp,
                                    fontStyle = FontStyle.Italic
                                ),
                                color = ChristmasSnowWhite.copy(alpha = 0.95f)
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Favorite,
                                    contentDescription = null,
                                    tint = ChristmasRed,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "With all my love",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontStyle = FontStyle.Italic
                                    ),
                                    color = ChristmasGoldBright
                                )
                            }
                        }
                    }

                    // Action buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onToggleFavorite,
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                                contentColor = if (letter.isFavorite) ChristmasGoldBright else ChristmasSnowWhite
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (letter.isFavorite) ChristmasGoldBright else ChristmasGold.copy(alpha = 0.4f)
                            )
                        ) {
                            Icon(
                                imageVector = if (letter.isFavorite) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (letter.isFavorite) "Cherished ❤️" else "Save Note",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }

                        OutlinedButton(
                            onClick = onToggleExpand,
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(
                                contentColor = ChristmasSnowWhite
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                ChristmasSnowWhite.copy(alpha = 0.3f)
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ExpandLess,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Close Envelope",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun LoveLettersWidgetPreview() {
    ChristmasTheme {
        LoveLettersWidget(modifier = Modifier.padding(16.dp))
    }
}
