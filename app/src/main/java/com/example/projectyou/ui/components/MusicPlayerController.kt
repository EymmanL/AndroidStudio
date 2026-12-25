package com.example.projectyou.ui.components

import android.media.MediaPlayer
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.rounded.VolumeDown
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.example.projectyou.ui.theme.ChristmasGold
import com.example.projectyou.ui.theme.ChristmasGoldBright
import com.example.projectyou.ui.theme.ChristmasMidnightBlue
import com.example.projectyou.ui.theme.ChristmasRed
import com.example.projectyou.ui.theme.ChristmasSnowWhite
import com.example.projectyou.ui.theme.ChristmasTheme
import kotlinx.coroutines.delay
import java.util.Locale

data class TrackInfo(
    val title: String,
    val artist: String,
    val durationSeconds: Int
)

val ChristmasPlaylist = listOf(
    TrackInfo("Christmas Romance - Snowman Theme", "ProjectYOU Holiday Ensemble", 225),
    TrackInfo("Midnight Snowflake Serenade", "Festive Strings & Piano", 198),
    TrackInfo("Warm Cocoa & Cosy Fireside", "Winter Acoustic Vibes", 240)
)

@Composable
fun MusicPlayerController(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var trackIndex by remember { mutableIntStateOf(0) }
    val currentTrack = ChristmasPlaylist[trackIndex % ChristmasPlaylist.size]

    var isPlaying by remember { mutableStateOf(true) }
    var currentProgressSeconds by remember { mutableFloatStateOf(0f) }
    var volume by remember { mutableFloatStateOf(0.8f) }
    var isMuted by remember { mutableStateOf(false) }
    var isAudioAvailable by remember { mutableStateOf(false) }

    // MediaPlayer initialization with graceful fallback if audio resource is absent
    val mediaPlayer = remember {
        try {
            val resId = context.resources.getIdentifier("snowman", "raw", context.packageName)
            if (resId != 0) {
                MediaPlayer.create(context, resId)?.apply {
                    isLooping = true
                    setVolume(0.8f, 0.8f)
                }
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    LaunchedEffect(mediaPlayer) {
        isAudioAvailable = mediaPlayer != null
        if (mediaPlayer != null) {
            try {
                mediaPlayer.start()
                isPlaying = true
            } catch (e: Exception) {
                isPlaying = false
                isAudioAvailable = false
            }
        }
    }

    // Play/Pause and Volume control handling
    LaunchedEffect(isPlaying, volume, isMuted) {
        mediaPlayer?.let { player ->
            try {
                if (isPlaying && !player.isPlaying) {
                    player.start()
                } else if (!isPlaying && player.isPlaying) {
                    player.pause()
                }
                val actualVolume = if (isMuted) 0f else volume
                player.setVolume(actualVolume, actualVolume)
            } catch (e: Exception) {}
        }
    }

    // Pause when app goes to background
    LifecycleEventEffect(Lifecycle.Event.ON_STOP) {
        mediaPlayer?.let { player ->
            try {
                if (player.isPlaying) {
                    player.pause()
                    isPlaying = false
                }
            } catch (e: Exception) {}
        }
    }

    // Release MediaPlayer on uncompose / exit
    DisposableEffect(Unit) {
        onDispose {
            try {
                mediaPlayer?.stop()
                mediaPlayer?.release()
            } catch (e: Exception) {}
        }
    }

    // Progress timer
    LaunchedEffect(isPlaying, currentTrack) {
        while (isPlaying) {
            delay(500)
            if (mediaPlayer != null && isAudioAvailable) {
                try {
                    currentProgressSeconds = (mediaPlayer.currentPosition / 1000).toFloat()
                    if (currentProgressSeconds >= currentTrack.durationSeconds) {
                        currentProgressSeconds = 0f
                    }
                } catch (e: Exception) {
                    if (currentProgressSeconds < currentTrack.durationSeconds) {
                        currentProgressSeconds += 0.5f
                    } else {
                        currentProgressSeconds = 0f
                    }
                }
            } else {
                if (currentProgressSeconds < currentTrack.durationSeconds) {
                    currentProgressSeconds += 0.5f
                } else {
                    currentProgressSeconds = 0f
                    trackIndex = (trackIndex + 1) % ChristmasPlaylist.size
                }
            }
        }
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = ChristmasGold.copy(alpha = 0.15f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        ChristmasGold.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = "Info",
                            tint = ChristmasGoldBright,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isAudioAvailable) "Snowman Theme Active 🎵" else "Silent Mode (Audio ready to be attached)",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Medium
                            ),
                            color = ChristmasGoldBright
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MusicNote,
                        contentDescription = "Music Player",
                        tint = ChristmasGoldBright,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(20.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(ChristmasRed, ChristmasGold)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MusicNote,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = currentTrack.title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = ChristmasSnowWhite,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = currentTrack.artist,
                        style = MaterialTheme.typography.bodySmall,
                        color = ChristmasSnowWhite.copy(alpha = 0.7f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Column {
                Slider(
                    value = currentProgressSeconds,
                    onValueChange = { newValue ->
                        currentProgressSeconds = newValue
                        mediaPlayer?.let { player ->
                            try {
                                player.seekTo((newValue * 1000).toInt())
                            } catch (e: Exception) {}
                        }
                    },
                    valueRange = 0f..currentTrack.durationSeconds.toFloat(),
                    colors = SliderDefaults.colors(
                        thumbColor = ChristmasGoldBright,
                        activeTrackColor = ChristmasGoldBright,
                        inactiveTrackColor = ChristmasSnowWhite.copy(alpha = 0.2f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = formatTime(currentProgressSeconds.toInt()),
                        style = MaterialTheme.typography.labelSmall,
                        color = ChristmasSnowWhite.copy(alpha = 0.6f)
                    )
                    Text(
                        text = formatTime(currentTrack.durationSeconds),
                        style = MaterialTheme.typography.labelSmall,
                        color = ChristmasSnowWhite.copy(alpha = 0.6f)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    IconButton(
                        onClick = { isMuted = !isMuted },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = if (isMuted || volume == 0f) Icons.AutoMirrored.Rounded.VolumeDown else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "Volume",
                            tint = ChristmasSnowWhite.copy(alpha = 0.8f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Slider(
                        value = if (isMuted) 0f else volume,
                        onValueChange = {
                            volume = it
                            isMuted = false
                        },
                        valueRange = 0f..1f,
                        colors = SliderDefaults.colors(
                            thumbColor = ChristmasSnowWhite,
                            activeTrackColor = ChristmasSnowWhite.copy(alpha = 0.7f),
                            inactiveTrackColor = ChristmasSnowWhite.copy(alpha = 0.2f)
                        ),
                        modifier = Modifier.width(90.dp)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = {
                            if (currentProgressSeconds > 3f) {
                                currentProgressSeconds = 0f
                            } else {
                                trackIndex = if (trackIndex > 0) trackIndex - 1 else ChristmasPlaylist.size - 1
                                currentProgressSeconds = 0f
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SkipPrevious,
                            contentDescription = "Previous Track",
                            tint = ChristmasSnowWhite,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Surface(
                        onClick = { isPlaying = !isPlaying },
                        shape = CircleShape,
                        color = ChristmasGoldBright,
                        shadowElevation = 6.dp
                    ) {
                        Box(
                            modifier = Modifier.padding(12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = if (isPlaying) "Pause" else "Play",
                                tint = ChristmasMidnightBlue,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                    IconButton(
                        onClick = {
                            trackIndex = (trackIndex + 1) % ChristmasPlaylist.size
                            currentProgressSeconds = 0f
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SkipNext,
                            contentDescription = "Next Track",
                            tint = ChristmasSnowWhite,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
        }
    }
}

private fun formatTime(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return String.format(Locale.US, "%02d:%02d", m, s)
}

@Preview
@Composable
fun MusicPlayerControllerPreview() {
    ChristmasTheme {
        MusicPlayerController(modifier = Modifier.padding(16.dp))
    }
}
