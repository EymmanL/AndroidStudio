package com.example.projectyou.ui.terminal

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectyou.ui.theme.HackerBlack
import com.example.projectyou.ui.theme.HackerDarkGray
import com.example.projectyou.ui.theme.HackerDimGreen
import com.example.projectyou.ui.theme.HackerGlowGreen
import com.example.projectyou.ui.theme.HackerGlowRed
import com.example.projectyou.ui.theme.HackerNeonGreen
import com.example.projectyou.ui.theme.HackerNeonRed
import com.example.projectyou.ui.theme.HackerSurfaceGray
import com.example.projectyou.ui.theme.HackerTextMuted
import com.example.projectyou.ui.theme.HackerTextWhite
import com.example.projectyou.ui.theme.HackerTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

enum class PinState { IDLE, ERROR, SUCCESS }

@Composable
fun HackerTerminalScreen(
    onAccessGranted: () -> Unit,
    modifier: Modifier = Modifier,
    targetPin: String = "6187"
) {
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    // Terminal messages
    val bootMessages = remember {
        listOf(
            "INITIALIZING SECURE PROTOCOL v61.87...",
            "SYSTEM ID: ONLY_FOR_YOU_OS...",
            "DECRYPTING HEART_STORAGE...",
            "AUTHENTICATION REQUIRED: ENTER SECRET KEY CODE."
        )
    }

    val grantedMessages = remember {
        listOf(
            "ACCESS GRANTED - WELCOME AGENT.",
            "DECRYPTING MAGICAL MEMORIES...",
            "DECRYPTING CHRISTMAS MAGIC...",
            "LAUNCHING HOLIDAY EXPERIENCE..."
        )
    }

    // State
    val printedLines = remember { mutableStateListOf<String>() }
    var currentTypingLine by remember { mutableStateOf("") }
    var isBooting by remember { mutableStateOf(true) }
    var isGrantedSequence by remember { mutableStateOf(false) }
    var pinInput by remember { mutableStateOf("") }
    var pinState by remember { mutableStateOf(PinState.IDLE) }
    var showHint by remember { mutableStateOf(false) }
    var selectedTargetPin by remember { mutableStateOf(targetPin) }

    // Shake animation for PIN error
    val shakeOffset = remember { Animatable(0f) }

    // Typewriter effect for initial boot
    LaunchedEffect(selectedTargetPin) {
        printedLines.clear()
        currentTypingLine = ""
        isBooting = true
        isGrantedSequence = false
        pinInput = ""
        pinState = PinState.IDLE

        for (message in bootMessages) {
            currentTypingLine = ""
            for (char in message) {
                currentTypingLine += char
                delay(25)
            }
            printedLines.add(currentTypingLine)
            currentTypingLine = ""
            delay(150)
        }
        isBooting = false
    }

    // Auto-scroll terminal lines
    LaunchedEffect(printedLines.size, currentTypingLine) {
        if (printedLines.isNotEmpty() || currentTypingLine.isNotEmpty()) {
            listState.animateScrollToItem(
                index = (printedLines.size).coerceAtLeast(0)
            )
        }
    }

    // Handle digit entry
    fun onDigitPress(digit: String) {
        if (isBooting || isGrantedSequence || pinState != PinState.IDLE) return
        if (pinInput.length < selectedTargetPin.length) {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            pinInput += digit

            if (pinInput.length == selectedTargetPin.length) {
                if (pinInput == selectedTargetPin) {
                    // Success!
                    pinState = PinState.SUCCESS
                    printedLines.add("> AUTHENTICATION: $pinInput")
                    printedLines.add("> VERIFYING CODE HASH...")

                    scope.launch {
                        delay(400)
                        isGrantedSequence = true
                        for (message in grantedMessages) {
                            currentTypingLine = ""
                            for (char in message) {
                                currentTypingLine += char
                                delay(25)
                            }
                            printedLines.add(currentTypingLine)
                            currentTypingLine = ""
                            delay(250)
                        }
                        delay(600)
                        onAccessGranted()
                    }
                } else {
                    // Error!
                    pinState = PinState.ERROR
                    printedLines.add("> AUTHENTICATION: $pinInput")
                    printedLines.add("> ERROR: INVALID PASSCODE. ACCESS DENIED.")

                    scope.launch {
                        // Trigger shake animation
                        repeat(4) {
                            shakeOffset.animateTo(12f, tween(50))
                            shakeOffset.animateTo(-12f, tween(50))
                        }
                        shakeOffset.animateTo(0f, tween(50))

                        delay(600)
                        pinInput = ""
                        pinState = PinState.IDLE
                    }
                }
            }
        }
    }

    fun onBackspacePress() {
        if (isBooting || isGrantedSequence || pinState != PinState.IDLE) return
        if (pinInput.isNotEmpty()) {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            pinInput = pinInput.dropLast(1)
        }
    }

    fun onClearPress() {
        if (isBooting || isGrantedSequence || pinState != PinState.IDLE) return
        if (pinInput.isNotEmpty()) {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            pinInput = ""
        }
    }

    fun skipBootAnimation() {
        if (isBooting) {
            isBooting = false
            printedLines.clear()
            printedLines.addAll(bootMessages)
            currentTypingLine = ""
        }
    }

    HackerTheme {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            containerColor = HackerBlack
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(HackerBlack)
            ) {
                // Subtle scanline overlay
                ScanlineOverlay()

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    // Terminal Header Bar
                    TerminalHeader(
                        isBooting = isBooting,
                        pinState = pinState,
                        onSkipBoot = { skipBootAnimation() },
                        onToggleHint = { showHint = !showHint }
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Optional PIN selection hint bar
                    if (showHint) {
                        PinHintSelector(
                            selectedPin = selectedTargetPin,
                            onPinSelected = { newPin ->
                                selectedTargetPin = newPin
                                showHint = false
                            }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    // Terminal Display Box
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .border(
                                width = 1.dp,
                                color = when (pinState) {
                                    PinState.ERROR -> HackerNeonRed
                                    PinState.SUCCESS -> HackerNeonGreen
                                    else -> HackerDimGreen
                                },
                                shape = RoundedCornerShape(12.dp)
                            ),
                        colors = CardDefaults.cardColors(
                            containerColor = HackerDarkGray.copy(alpha = 0.9f)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp)
                        ) {
                            LazyColumn(
                                state = listState,
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                items(printedLines) { line ->
                                    TerminalTextLine(text = line, isSuccess = line.startsWith("ACCESS GRANTED"))
                                }

                                if (currentTypingLine.isNotEmpty()) {
                                    item {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            TerminalTextLine(text = currentTypingLine)
                                            BlinkingCursor()
                                        }
                                    }
                                } else if (!isBooting && !isGrantedSequence) {
                                    item {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = "> ENTER PASSCODE: ",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = HackerNeonGreen,
                                                fontFamily = FontFamily.Monospace
                                            )
                                            BlinkingCursor()
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // PIN Display & Keypad Section
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
                    ) {
                        PinInputDisplay(
                            input = pinInput,
                            targetLength = selectedTargetPin.length,
                            pinState = pinState
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Keypad
                    NumericKeypad(
                        enabled = !isBooting && !isGrantedSequence && pinState == PinState.IDLE,
                        onDigitClick = { onDigitPress(it) },
                        onBackspaceClick = { onBackspacePress() },
                        onClearClick = { onClearPress() }
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
fun TerminalHeader(
    isBooting: Boolean,
    pinState: PinState,
    onSkipBoot: () -> Unit,
    onToggleHint: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .border(1.dp, HackerDimGreen.copy(alpha = 0.5f), RoundedCornerShape(10.dp)),
        color = HackerSurfaceGray
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(
                            when (pinState) {
                                PinState.ERROR -> HackerNeonRed
                                PinState.SUCCESS -> HackerNeonGreen
                                else -> if (isBooting) Color.Yellow else HackerNeonGreen
                            }
                        )
                )
                Text(
                    text = "ONLY_FOR_YOU_OS v61.87",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold
                    ),
                    color = HackerTextWhite
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (isBooting) {
                    TextButton(
                        onClick = onSkipBoot,
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.FastForward,
                            contentDescription = "Skip Boot",
                            tint = HackerNeonGreen,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "SKIP",
                            style = MaterialTheme.typography.labelSmall,
                            color = HackerNeonGreen
                        )
                    }
                } else {
                    TextButton(
                        onClick = onToggleHint,
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Hint",
                            tint = HackerNeonGreen.copy(alpha = 0.8f),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "PIN HINT",
                            style = MaterialTheme.typography.labelSmall,
                            color = HackerNeonGreen.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PinHintSelector(
    selectedPin: String,
    onPinSelected: (String) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .border(1.dp, HackerNeonGreen.copy(alpha = 0.4f), RoundedCornerShape(8.dp)),
        color = HackerDarkGray
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "HACKER DECRYPTOR HINT:",
                style = MaterialTheme.typography.labelMedium,
                color = HackerNeonGreen,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Select secret authentication PIN code below to test authentication:",
                style = MaterialTheme.typography.labelSmall,
                color = HackerTextWhite.copy(alpha = 0.8f)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("6187", "2024", "1402").forEach { presetPin ->
                    val isSelected = selectedPin == presetPin
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (isSelected) HackerNeonGreen else HackerSurfaceGray)
                            .clickable { onPinSelected(presetPin) }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "PIN $presetPin",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = if (isSelected) HackerBlack else HackerNeonGreen
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TerminalTextLine(
    text: String,
    isSuccess: Boolean = false
) {
    val color = when {
        text.contains("ERROR") || text.contains("DENIED") -> HackerNeonRed
        text.contains("ACCESS GRANTED") || isSuccess -> HackerNeonGreen
        text.startsWith(">") -> HackerNeonGreen
        else -> HackerTextWhite
    }

    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium.copy(
            fontFamily = FontFamily.Monospace,
            lineHeight = 20.sp
        ),
        color = color
    )
}

@Composable
fun BlinkingCursor() {
    val infiniteTransition = rememberInfiniteTransition(label = "cursor")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Text(
        text = "█",
        style = MaterialTheme.typography.bodyMedium.copy(
            fontFamily = FontFamily.Monospace
        ),
        color = HackerNeonGreen.copy(alpha = alpha)
    )
}

@Composable
fun PinInputDisplay(
    input: String,
    targetLength: Int,
    pinState: PinState
) {
    val containerBg by animateColorAsState(
        targetValue = when (pinState) {
            PinState.ERROR -> HackerGlowRed
            PinState.SUCCESS -> HackerGlowGreen
            else -> HackerSurfaceGray
        },
        label = "bg"
    )

    val borderColor by animateColorAsState(
        targetValue = when (pinState) {
            PinState.ERROR -> HackerNeonRed
            PinState.SUCCESS -> HackerNeonGreen
            else -> HackerDimGreen
        },
        label = "border"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .border(1.dp, borderColor, RoundedCornerShape(14.dp)),
        color = containerBg
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = when (pinState) {
                    PinState.ERROR -> "ACCESS DENIED - RETRY CODE"
                    PinState.SUCCESS -> "ACCESS GRANTED"
                    else -> "AUTHENTICATION PASSCODE REQUIRED"
                },
                style = MaterialTheme.typography.labelMedium.copy(
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                ),
                color = when (pinState) {
                    PinState.ERROR -> HackerNeonRed
                    PinState.SUCCESS -> HackerNeonGreen
                    else -> HackerNeonGreen.copy(alpha = 0.8f)
                }
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (i in 0 until targetLength) {
                    val isFilled = i < input.length
                    PinSlot(
                        isFilled = isFilled,
                        pinState = pinState,
                        digit = if (isFilled) input[i].toString() else ""
                    )
                }
            }
        }
    }
}

@Composable
fun PinSlot(
    isFilled: Boolean,
    pinState: PinState,
    digit: String
) {
    val slotColor by animateColorAsState(
        targetValue = when {
            pinState == PinState.ERROR -> HackerNeonRed
            pinState == PinState.SUCCESS -> HackerNeonGreen
            isFilled -> HackerNeonGreen
            else -> HackerSurfaceGray
        },
        label = "slotColor"
    )

    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(HackerDarkGray)
            .border(
                width = if (isFilled) 2.dp else 1.dp,
                color = slotColor,
                shape = RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        if (isFilled) {
            if (pinState == PinState.SUCCESS) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = HackerNeonGreen,
                    modifier = Modifier.size(24.dp)
                )
            } else if (pinState == PinState.ERROR) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = null,
                    tint = HackerNeonRed,
                    modifier = Modifier.size(24.dp)
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .clip(CircleShape)
                        .background(HackerNeonGreen)
                        .shadow(6.dp, CircleShape, spotColor = HackerNeonGreen)
                )
            }
        }
    }
}

@Composable
fun NumericKeypad(
    enabled: Boolean,
    onDigitClick: (String) -> Unit,
    onBackspaceClick: () -> Unit,
    onClearClick: () -> Unit
) {
    val keypadGrid = listOf(
        listOf("1", "2", "3"),
        listOf("4", "5", "6"),
        listOf("7", "8", "9"),
        listOf("C", "0", "DEL")
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        for (row in keypadGrid) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                for (key in row) {
                    KeypadButton(
                        modifier = Modifier.weight(1f),
                        key = key,
                        enabled = enabled,
                        onClick = {
                            when (key) {
                                "DEL" -> onBackspaceClick()
                                "C" -> onClearClick()
                                else -> onDigitClick(key)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun KeypadButton(
    modifier: Modifier = Modifier,
    key: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }

    Surface(
        modifier = modifier
            .height(56.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(
                width = 1.dp,
                color = if (enabled) HackerDimGreen.copy(alpha = 0.6f) else HackerSurfaceGray,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        color = HackerSurfaceGray,
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (key) {
                "DEL" -> Icon(
                    imageVector = Icons.AutoMirrored.Filled.Backspace,
                    contentDescription = "Backspace",
                    tint = if (enabled) HackerNeonGreen else HackerTextMuted,
                    modifier = Modifier.size(20.dp)
                )
                "C" -> Text(
                    text = "CLR",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold
                    ),
                    color = if (enabled) HackerNeonRed else HackerTextMuted
                )
                else -> Text(
                    text = key,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold
                    ),
                    color = if (enabled) HackerNeonGreen else HackerTextMuted
                )
            }
        }
    }
}

@Composable
fun ScanlineOverlay() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawWithContent {
                drawContent()
                val scanlineHeight = 4f
                var y = 0f
                val canvasHeight = size.height
                val canvasWidth = size.width
                val lineGap = 8f

                while (y < canvasHeight) {
                    drawLine(
                        color = Color.Black.copy(alpha = 0.15f),
                        start = Offset(0f, y),
                        end = Offset(canvasWidth, y),
                        strokeWidth = scanlineHeight
                    )
                    y += lineGap
                }
            }
    )
}

@Preview(name = "Hacker Terminal Preview", showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun HackerTerminalScreenPreview() {
    HackerTheme {
        HackerTerminalScreen(onAccessGranted = {})
    }
}
