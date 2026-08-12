package com.example.ui.theme

import android.graphics.Color as AndroidColor
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.model.DefaultData

fun String.toComposeColor(fallback: Color = LovebothPink): Color {
    return try {
        Color(AndroidColor.parseColor(this))
    } catch (e: Exception) {
        fallback
    }
}

@Composable
fun LovebothTheme(
    themePresetId: String = "pastel_love",
    isDarkMode: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val preset = DefaultData.THEMES.find { it.id == themePresetId } ?: DefaultData.THEMES[0]

    val primaryColor = preset.primaryHex.toComposeColor(LovebothPink)
    val secondaryColor = preset.secondaryHex.toComposeColor(LovebothLavender)
    val bgColor = if (isDarkMode) MidnightBg else preset.backgroundHex.toComposeColor(LovebothBgLight)
    val cardColor = if (isDarkMode) MidnightCard else preset.cardHex.toComposeColor(LovebothCardLight)
    val onBgColor = if (isDarkMode) MidnightText else LovebothTextDark

    val colorScheme = if (isDarkMode) {
        darkColorScheme(
            primary = primaryColor,
            secondary = secondaryColor,
            tertiary = LovebothPink,
            background = bgColor,
            surface = cardColor,
            onBackground = onBgColor,
            onSurface = onBgColor,
            primaryContainer = Color(0xFF2A2838),
            surfaceVariant = Color(0xFF272433)
        )
    } else {
        lightColorScheme(
            primary = primaryColor,
            secondary = secondaryColor,
            tertiary = LovebothLavender,
            background = bgColor,
            surface = cardColor,
            onBackground = onBgColor,
            onSurface = onBgColor,
            primaryContainer = LovebothBorderLight,
            surfaceVariant = Color(0xFFFDF2F7)
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
