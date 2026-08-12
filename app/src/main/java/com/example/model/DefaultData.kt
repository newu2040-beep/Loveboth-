package com.example.model

import com.example.R

object DefaultData {
    val SAMPLE_FRAMES = listOf(
        FrameItem(
            id = "lavender_dream",
            title = "Lavender Dream",
            category = "Cute",
            description = "A soft lavender frame adorned with tiny flowers for your dreamy moments.",
            isPro = true,
            defaultColorHex = "#C8B1FB",
            availableColorHexes = listOf("#C8B1FB", "#FFC0DB", "#FFE8B5", "#C1F4D3", "#BDE4FF", "#282634"),
            drawableResId = R.drawable.lavender_frame_3d,
            styleType = FrameStyleType.LAVENDER_DREAM_3D
        ),
        FrameItem(
            id = "cottagecore",
            title = "Cottagecore",
            category = "Nature",
            description = "A delicate oval floral vine frame with vintage countryside charm.",
            isPro = false,
            defaultColorHex = "#EBDDC3",
            availableColorHexes = listOf("#EBDDC3", "#FFD6E8", "#D2F0DA", "#FFFFFF", "#3D3A36"),
            styleType = FrameStyleType.COTTAGECORE_OVAL
        ),
        FrameItem(
            id = "love_note",
            title = "Love Note",
            category = "Romantic",
            description = "Sweet heart-shaped cutout frame with cute pastel accent hearts.",
            isPro = false,
            defaultColorHex = "#FFAEC9",
            availableColorHexes = listOf("#FFAEC9", "#E1BEE7", "#FFF2B2", "#B2EBF2", "#2B2836"),
            styleType = FrameStyleType.LOVE_NOTE_HEART
        ),
        FrameItem(
            id = "dreamy_day",
            title = "Dreamy Day",
            category = "Cute",
            description = "Soft fluffy cloud frame on pastel sky blue backdrop with lavender buds.",
            isPro = false,
            defaultColorHex = "#C3E2FF",
            availableColorHexes = listOf("#C3E2FF", "#E8D0FF", "#FFDAE0", "#FFFFFF", "#1E2A38"),
            styleType = FrameStyleType.DREAMY_DAY_CLOUDS
        ),
        FrameItem(
            id = "polaroid_classic",
            title = "Polaroid Memories",
            category = "Polaroid",
            description = "Nostalgic instant polaroid frame with handwritten date caption space.",
            isPro = false,
            defaultColorHex = "#FAFAFA",
            availableColorHexes = listOf("#FAFAFA", "#FFF3E0", "#F3E5F5", "#E0F2F1", "#212121"),
            styleType = FrameStyleType.POLAROID_CLASSIC
        ),
        FrameItem(
            id = "vintage_film",
            title = "90s Film Strip",
            category = "Film",
            description = "Authentic analog film reel border with frame numbers and sprockets.",
            isPro = true,
            defaultColorHex = "#1F1F24",
            availableColorHexes = listOf("#1F1F24", "#3E2723", "#424242", "#FAFAFA"),
            styleType = FrameStyleType.VINTAGE_FILM_STRIP
        ),
        FrameItem(
            id = "y2k_gloss",
            title = "Y2K Glitter Heart",
            category = "Y2K",
            description = "Glossy chrome and sparkling glitter heart frame from the early 2000s.",
            isPro = true,
            defaultColorHex = "#F48FB1",
            availableColorHexes = listOf("#F48FB1", "#CE93D8", "#80DEEA", "#FFF59D"),
            styleType = FrameStyleType.Y2K_CHROME_HEARTS
        ),
        FrameItem(
            id = "minimal_editorial",
            title = "Minimal Luxe",
            category = "Minimal",
            description = "Clean, generous white margins and ultra-thin elegant borders.",
            isPro = false,
            defaultColorHex = "#FFFFFF",
            availableColorHexes = listOf("#FFFFFF", "#F5F5F7", "#EFEBE9", "#111111"),
            styleType = FrameStyleType.MINIMAL_EDITORIAL
        ),
        FrameItem(
            id = "scrapbook_bows",
            title = "Pastel Ribbon Bows",
            category = "Scrapbook",
            description = "Coquette style frame decorated with cute silky ribbon bows.",
            isPro = false,
            defaultColorHex = "#FFE4EC",
            availableColorHexes = listOf("#FFE4EC", "#E8E0FF", "#DCF7E3", "#332938"),
            styleType = FrameStyleType.SCRAPBOOK_BOWS
        ),
        FrameItem(
            id = "pastel_stars",
            title = "Starlight Sparkles",
            category = "Cute",
            description = "Playful frame sprinkled with 3D glowing stars and sparkles.",
            isPro = false,
            defaultColorHex = "#FFF5C0",
            availableColorHexes = listOf("#FFF5C0", "#E0CEFF", "#FFC5E0", "#BFEFFF"),
            styleType = FrameStyleType.PASTEL_STARS
        )
    )

    val THEMES = listOf(
        ThemePreset(
            id = "pastel_love",
            name = "Pastel Love",
            description = "Soft pastels for a cute and dreamy vibe",
            isDark = false,
            primaryHex = "#C099F8",
            secondaryHex = "#FFB2D6",
            backgroundHex = "#FAF7FC",
            cardHex = "#FFFFFF",
            accentColors = listOf("#FFB2D6", "#C099F8", "#90E0EF", "#FFD166"),
            cameraDrawableResId = R.drawable.theme_pink_camera
        ),
        ThemePreset(
            id = "creamy_beige",
            name = "Creamy Beige",
            description = "Warm neutrals for a cozy aesthetic",
            isDark = false,
            primaryHex = "#C49A6C",
            secondaryHex = "#EEDCC8",
            backgroundHex = "#FAF6F0",
            cardHex = "#FFFFFF",
            accentColors = listOf("#D4A373", "#FAEDCD", "#E9D8A6", "#CCD5AE"),
            cameraDrawableResId = R.drawable.theme_beige_camera
        ),
        ThemePreset(
            id = "mint_fresh",
            name = "Mint Fresh",
            description = "Fresh mint tones for a clean and calm feel",
            isDark = false,
            primaryHex = "#4EA896",
            secondaryHex = "#B3F5E6",
            backgroundHex = "#F2FAF8",
            cardHex = "#FFFFFF",
            accentColors = listOf("#4EA896", "#A8DADC", "#457B9D", "#E0FBFC"),
            cameraDrawableResId = R.drawable.theme_mint_camera
        ),
        ThemePreset(
            id = "lavender_dream_theme",
            name = "Lavender Dream",
            description = "Purple and floral tones for romantic souls",
            isDark = false,
            primaryHex = "#8E72EC",
            secondaryHex = "#E1D5FE",
            backgroundHex = "#F7F4FD",
            cardHex = "#FFFFFF",
            accentColors = listOf("#8E72EC", "#D8BBFF", "#FFB3C6", "#C0FDFF"),
            cameraDrawableResId = R.drawable.lavender_frame_3d
        ),
        ThemePreset(
            id = "baby_blue",
            name = "Baby Blue",
            description = "Soft blue and cloud-inspired light colors",
            isDark = false,
            primaryHex = "#53A2BE",
            secondaryHex = "#CBE4F9",
            backgroundHex = "#F4F9FD",
            cardHex = "#FFFFFF",
            accentColors = listOf("#53A2BE", "#A3CEF1", "#EFF6EE", "#D8E2DC"),
            cameraDrawableResId = R.drawable.theme_mint_camera
        ),
        ThemePreset(
            id = "cherry_pop",
            name = "Cherry Pop",
            description = "Playful pink and bright red aesthetic",
            isDark = false,
            primaryHex = "#E63946",
            secondaryHex = "#FFCCD5",
            backgroundHex = "#FFF5F6",
            cardHex = "#FFFFFF",
            accentColors = listOf("#E63946", "#FF758F", "#FFB3C6", "#FF8FA3"),
            cameraDrawableResId = R.drawable.theme_pink_camera
        ),
        ThemePreset(
            id = "y2k_gloss_theme",
            name = "Y2K Gloss",
            description = "Glossy colorful metallic styling",
            isDark = false,
            primaryHex = "#D62828",
            secondaryHex = "#F15BB5",
            backgroundHex = "#FCF7FC",
            cardHex = "#FFFFFF",
            accentColors = listOf("#F15BB5", "#00F5D4", "#00BBF9", "#FEE440"),
            cameraDrawableResId = R.drawable.theme_pink_camera
        ),
        ThemePreset(
            id = "midnight",
            name = "Midnight",
            description = "Deep dark theme for a bold and classy look",
            isDark = true,
            primaryHex = "#A882FF",
            secondaryHex = "#2A2838",
            backgroundHex = "#12111A",
            cardHex = "#1E1C28",
            accentColors = listOf("#A882FF", "#3F3B54", "#615783", "#231F33"),
            cameraDrawableResId = R.drawable.theme_dark_camera
        ),
        ThemePreset(
            id = "monochrome",
            name = "Monochrome",
            description = "Clean black-and-white editorial appearance",
            isDark = true,
            primaryHex = "#FFFFFF",
            secondaryHex = "#333333",
            backgroundHex = "#0D0D0D",
            cardHex = "#1A1A1A",
            accentColors = listOf("#FFFFFF", "#CCCCCC", "#888888", "#444444"),
            cameraDrawableResId = R.drawable.theme_dark_camera
        )
    )

    val FILTERS = listOf(
        FilterItem("original", "Original"),
        FilterItem("soft", "Soft Glow", overlayColorHex = "#22FFE0ED", brightnessBoost = 5f, saturationBoost = 1.05f),
        FilterItem("cream", "Creamy Warm", overlayColorHex = "#22FFF3E0", brightnessBoost = 8f, temperatureBoost = 15f),
        FilterItem("dreamy", "Dreamy Lilac", overlayColorHex = "#28F3E5F5", saturationBoost = 1.1f),
        FilterItem("vintage", "Vintage 90s", overlayColorHex = "#22EFEBE9", sepiaAmount = 0.35f, contrastBoost = 1.1f),
        FilterItem("film", "Film Grain", overlayColorHex = "#1F3E2723", contrastBoost = 1.15f),
        FilterItem("warm", "Golden Hour", overlayColorHex = "#30FFE0B2", temperatureBoost = 25f),
        FilterItem("cool", "Cool Mist", overlayColorHex = "#28E0F7FA", temperatureBoost = -20f),
        FilterItem("pink", "Pink Romance", overlayColorHex = "#33F8BBD0", saturationBoost = 1.2f),
        FilterItem("lavender", "Lavender Haze", overlayColorHex = "#33E1BEE7"),
        FilterItem("mono", "Monochrome", sepiaAmount = 1.0f, contrastBoost = 1.2f)
    )

    val ASPECT_RATIOS = listOf(
        AspectRatioOption("1:1 Square", 1.0f),
        AspectRatioOption("3:4 Portrait", 0.75f),
        AspectRatioOption("4:3 Classic", 1.33f),
        AspectRatioOption("9:16 Story", 0.5625f),
        AspectRatioOption("16:9 Landscape", 1.777f),
        AspectRatioOption("2:3 Photo", 0.666f),
        AspectRatioOption("4:5 Feed", 0.8f),
        AspectRatioOption("Photo Strip", 0.33f, isStrip = true),
        AspectRatioOption("Polaroid", 0.82f, isPolaroid = true)
    )

    val STICKERS = listOf(
        StickerItem("s1", "💖", "Hearts"),
        StickerItem("s2", "🎀", "Bows"),
        StickerItem("s3", "🌸", "Flowers"),
        StickerItem("s4", "✨", "Sparkles"),
        StickerItem("s5", "☁️", "Clouds"),
        StickerItem("s6", "⭐", "Stars"),
        StickerItem("s7", "🧸", "Cute"),
        StickerItem("s8", "💌", "Love"),
        StickerItem("s9", "🦋", "Cute"),
        StickerItem("s10", "🍒", "Food"),
        StickerItem("s11", "🍭", "Food"),
        StickerItem("s12", "📸", "Y2K"),
        StickerItem("s13", "🕊️", "Love"),
        StickerItem("s14", "💫", "Sparkles"),
        StickerItem("s15", "🌷", "Flowers"),
        StickerItem("s16", "🧁", "Food")
    )
}
