package com.example.projectyou.ui.dashboard

import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Collections
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.Park
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectyou.ui.components.ChristmasTreeWidget
import com.example.projectyou.ui.components.FallingSnowEffect
import com.example.projectyou.ui.components.LoveLettersWidget
import com.example.projectyou.ui.components.MemoryGalleryWidget
import com.example.projectyou.ui.components.MusicPlayerController
import com.example.projectyou.ui.components.WishingTreeWidget
import com.example.projectyou.ui.theme.ChristmasDarkBlue
import com.example.projectyou.ui.theme.ChristmasEmerald
import com.example.projectyou.ui.theme.ChristmasGold
import com.example.projectyou.ui.theme.ChristmasGoldBright
import com.example.projectyou.ui.theme.ChristmasMidnightBlue
import com.example.projectyou.ui.theme.ChristmasRed
import com.example.projectyou.ui.theme.ChristmasSnowWhite
import com.example.projectyou.ui.theme.ChristmasTheme

enum class DashboardTab(
    val title: String,
    val icon: ImageVector,
    val badgeText: String
) {
    GIFTS("Gifts & Tree", Icons.Rounded.CardGiftcard, "🎄"),
    MEMORIES("Memories", Icons.Rounded.Collections, "📸"),
    LOVE_LETTERS("Love Letters", Icons.Rounded.Mail, "💌"),
    WISHING_TREE("Wishing Tree", Icons.Rounded.Park, "⭐")
}

@Composable
fun MagicalDashboardScreen(
    onRelockTerminal: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableStateOf(DashboardTab.GIFTS) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ChristmasMidnightBlue)
    ) {
        // Falling snow effect runs continuously across tab switches
        FallingSnowEffect(
            modifier = Modifier.fillMaxSize(),
            flakeCount = 70
        )

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
            bottomBar = {
                NavigationBar(
                    containerColor = ChristmasDarkBlue.copy(alpha = 0.95f),
                    contentColor = ChristmasGoldBright,
                    tonalElevation = 8.dp
                ) {
                    DashboardTab.entries.forEach { tab ->
                        val isSelected = selectedTab == tab
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { selectedTab = tab },
                            icon = {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.title,
                                    tint = if (isSelected) ChristmasGoldBright else ChristmasSnowWhite.copy(alpha = 0.6f)
                                )
                            },
                            label = {
                                Text(
                                    text = "${tab.badgeText} ${tab.title}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        fontSize = 11.sp
                                    ),
                                    color = if (isSelected) ChristmasGoldBright else ChristmasSnowWhite.copy(alpha = 0.6f)
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = ChristmasEmerald.copy(alpha = 0.35f)
                            )
                        )
                    }
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Spacer(modifier = Modifier.height(4.dp))

                // Top Header Banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(26.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    ChristmasRed,
                                    Color(0xFF800F12),
                                    ChristmasEmerald
                                )
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = ChristmasGoldBright.copy(alpha = 0.25f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = ChristmasGoldBright,
                                    modifier = Modifier
                                        .padding(8.dp)
                                        .size(22.dp)
                                )
                            }
                            Text(
                                text = "SYSTEM DECRYPTED • MAGICAL MODE ACTIVE",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.2.sp
                                ),
                                color = ChristmasGoldBright
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "This content has been changed.",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.ExtraBold
                            ),
                            color = ChristmasSnowWhite
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "This content has been changed.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                lineHeight = 18.sp
                            ),
                            color = ChristmasSnowWhite.copy(alpha = 0.9f)
                        )
                    }
                }

                // Persistent Background Music Player (Playing across Memory Gallery & Love Letters)
                MusicPlayerController()

                // Active Tab Content
                when (selectedTab) {
                    DashboardTab.GIFTS -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Card(
                                modifier = Modifier.weight(1f),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                ),
                                shape = RoundedCornerShape(20.dp),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    ChristmasGold.copy(alpha = 0.25f)
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = ChristmasGoldBright,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Text(
                                        text = "STATUS",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ChristmasSnowWhite.copy(alpha = 0.6f)
                                    )
                                    Text(
                                        text = "ACCESS GRANTED",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = ChristmasSnowWhite
                                    )
                                }
                            }

                            Card(
                                modifier = Modifier.weight(1f),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                ),
                                shape = RoundedCornerShape(20.dp),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    ChristmasGold.copy(alpha = 0.25f)
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Favorite,
                                        contentDescription = null,
                                        tint = ChristmasRed,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Text(
                                        text = "HOLIDAY MAGIC",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ChristmasSnowWhite.copy(alpha = 0.6f)
                                    )
                                    Text(
                                        text = "100% UNLOCKED",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = ChristmasSnowWhite
                                    )
                                }
                            }
                        }

                        ChristmasTreeWidget()
                    }

                    DashboardTab.MEMORIES -> {
                        MemoryGalleryWidget()
                    }

                    DashboardTab.LOVE_LETTERS -> {
                        LoveLettersWidget()
                    }

                    DashboardTab.WISHING_TREE -> {
                        WishingTreeWidget()
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Relock Action Button
                OutlinedButton(
                    onClick = onRelockTerminal,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = ChristmasGoldBright
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        1.5.dp,
                        ChristmasGoldBright.copy(alpha = 0.6f)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "RELOCK TERMINAL",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Preview(name = "Magical Dashboard Preview", showBackground = true)
@Composable
fun MagicalDashboardScreenPreview() {
    ChristmasTheme {
        MagicalDashboardScreen(onRelockTerminal = {})
    }
}
