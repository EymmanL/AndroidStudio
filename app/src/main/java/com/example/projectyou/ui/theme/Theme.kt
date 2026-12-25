package com.example.projectyou.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

val HackerColorScheme = darkColorScheme(
    primary = HackerNeonGreen,
    onPrimary = HackerBlack,
    primaryContainer = HackerDarkGray,
    onPrimaryContainer = HackerNeonGreen,
    secondary = HackerDimGreen,
    onSecondary = HackerBlack,
    background = HackerBlack,
    onBackground = HackerNeonGreen,
    surface = HackerDarkGray,
    onSurface = HackerNeonGreen,
    surfaceVariant = HackerSurfaceGray,
    onSurfaceVariant = HackerTextWhite,
    error = HackerNeonRed,
    onError = HackerBlack
)

val ChristmasColorScheme = darkColorScheme(
    primary = ChristmasGold,
    onPrimary = ChristmasMidnightBlue,
    primaryContainer = ChristmasEmeraldDark,
    onPrimaryContainer = ChristmasGoldBright,
    secondary = ChristmasRed,
    onSecondary = ChristmasSnowWhite,
    secondaryContainer = ChristmasRedDark,
    onSecondaryContainer = ChristmasSnowWhite,
    tertiary = ChristmasEmerald,
    onTertiary = ChristmasSnowWhite,
    background = ChristmasMidnightBlue,
    onBackground = ChristmasSnowWhite,
    surface = ChristmasDarkBlue,
    onSurface = ChristmasSnowWhite,
    surfaceVariant = ChristmasCardSurface,
    onSurfaceVariant = ChristmasSnowWhite,
    outline = ChristmasGoldBright.copy(alpha = 0.5f),
    error = ChristmasRed,
    onError = ChristmasSnowWhite
)

@Composable
fun HackerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = HackerColorScheme,
        typography = HackerTypography,
        content = content
    )
}

@Composable
fun ChristmasTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ChristmasColorScheme,
        typography = Typography,
        content = content
    )
}

@Composable
fun ProjectYOUTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
