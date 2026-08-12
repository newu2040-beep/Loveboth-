package com.example.model

import androidx.compose.ui.graphics.Color

data class FrameItem(
    val id: String,
    val title: String,
    val category: String,
    val description: String,
    val isPro: Boolean = false,
    val defaultColorHex: String = "#C0A6FF",
    val availableColorHexes: List<String> = listOf("#C0A6FF", "#FFB5D5", "#FFF3D6", "#C3F3D7", "#BBE5FF", "#222129"),
    val drawableResId: Int? = null,
    val styleType: FrameStyleType = FrameStyleType.LAVENDER_DREAM_3D
)

enum class FrameStyleType {
    LAVENDER_DREAM_3D,
    COTTAGECORE_OVAL,
    LOVE_NOTE_HEART,
    DREAMY_DAY_CLOUDS,
    POLAROID_CLASSIC,
    VINTAGE_FILM_STRIP,
    Y2K_CHROME_HEARTS,
    MINIMAL_EDITORIAL,
    SCRAPBOOK_BOWS,
    PASTEL_STARS,
    BOTANICAL_LEAVES
}

enum class FrameCategory(val displayName: String, val iconName: String) {
    ALL("All Frames", "grid"),
    MINIMAL("Minimal", "crop_square"),
    CUTE("Cute", "favorite"),
    POLAROID("Polaroid", "photo_camera"),
    FILM("Film", "movie"),
    RETRO("Retro", "radio"),
    ROMANTIC("Romantic", "favorite_border"),
    Y2K("Y2K", "auto_awesome"),
    SCRAPBOOK("Scrapbook", "auto_stories"),
    NATURE("Nature", "eco")
}

data class ThemePreset(
    val id: String,
    val name: String,
    val description: String,
    val isDark: Boolean = false,
    val primaryHex: String,
    val secondaryHex: String,
    val backgroundHex: String,
    val cardHex: String,
    val accentColors: List<String>,
    val cameraDrawableResId: Int? = null
)

data class FilterItem(
    val id: String,
    val name: String,
    val category: String = "Aesthetic",
    val overlayColorHex: String? = null,
    val brightnessBoost: Float = 0f,
    val contrastBoost: Float = 1f,
    val saturationBoost: Float = 1f,
    val sepiaAmount: Float = 0f,
    val temperatureBoost: Float = 0f
)

data class AspectRatioOption(
    val name: String,
    val ratio: Float,
    val isStrip: Boolean = false,
    val isPolaroid: Boolean = false
)

data class StickerItem(
    val id: String,
    val emojiOrIcon: String,
    val category: String,
    val isCustomImage: Boolean = false,
    val imageUri: String? = null,
    var xRatio: Float = 0.5f,
    var yRatio: Float = 0.5f,
    var scale: Float = 1f,
    var rotation: Float = 0f,
    var opacity: Float = 1f
)

data class TextOverlayItem(
    val id: String,
    val text: String,
    val colorHex: String = "#1A1A24",
    val bgHex: String = "#FFFFFF",
    val fontSizeSp: Int = 18,
    var xRatio: Float = 0.5f,
    var yRatio: Float = 0.8f,
    var rotation: Float = 0f
)

data class AdjustmentState(
    val brightness: Float = 0f, // -100 to 100
    val contrast: Float = 100f,  // 0 to 200
    val saturation: Float = 100f, // 0 to 200
    val temperature: Float = 0f, // -50 to 50
    val tint: Float = 0f,        // -50 to 50
    val vignette: Float = 0f,    // 0 to 100
    val grain: Float = 0f,        // 0 to 100
    val cornerRadiusDp: Float = 16f, // 0 to 36dp
    val frameBorderWidthDp: Float = 0f, // 0 to 10dp
    val showWatermark: Boolean = true,
    val watermarkText: String = "✦ Loveboth Memories"
)
