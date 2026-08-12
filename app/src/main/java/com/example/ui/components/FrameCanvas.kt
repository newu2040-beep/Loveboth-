package com.example.ui.components

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.*
import com.example.ui.theme.toComposeColor

@Composable
fun FrameCanvas(
    frame: FrameItem,
    frameColorHex: String,
    aspectRatio: Float,
    isStrip: Boolean = false,
    isPolaroid: Boolean = false,
    photoUris: List<String> = emptyList(),
    selectedFilter: FilterItem = DefaultData.FILTERS[0],
    adjustments: AdjustmentState = AdjustmentState(),
    stickers: List<StickerItem> = emptyList(),
    textOverlays: List<TextOverlayItem> = emptyList(),
    onPhotoClick: (Int) -> Unit = {},
    onRemoveSticker: (String) -> Unit = {},
    onRemoveText: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val frameColor = frameColorHex.toComposeColor(Color(0xFFC099F8))

    Box(
        modifier = modifier
            .aspectRatio(aspectRatio)
            .shadow(12.dp, RoundedCornerShape(24.dp))
            .background(Color.White, RoundedCornerShape(24.dp))
            .clip(RoundedCornerShape(24.dp))
            .testTag("frame_canvas")
    ) {
        when {
            isStrip -> {
                FilmStripLayout(
                    frameColor = frameColor,
                    photoUris = photoUris,
                    selectedFilter = selectedFilter,
                    adjustments = adjustments,
                    onPhotoClick = onPhotoClick
                )
            }
            isPolaroid -> {
                PolaroidLayout(
                    frameColor = frameColor,
                    photoUri = photoUris.firstOrNull(),
                    selectedFilter = selectedFilter,
                    adjustments = adjustments,
                    onPhotoClick = { onPhotoClick(0) }
                )
            }
            else -> {
                CustomFrameDecoration(
                    frame = frame,
                    frameColor = frameColor,
                    photoUris = photoUris,
                    selectedFilter = selectedFilter,
                    adjustments = adjustments,
                    onPhotoClick = onPhotoClick
                )
            }
        }

        // Overlay Stickers
        stickers.forEach { sticker ->
            StickerOverlayView(
                sticker = sticker,
                onRemove = { onRemoveSticker(sticker.id) }
            )
        }

        // Overlay Text
        textOverlays.forEach { textOverlay ->
            TextOverlayView(
                textOverlay = textOverlay,
                onRemove = { onRemoveText(textOverlay.id) }
            )
        }

        // Aesthetic Watermark Stamp
        if (adjustments.showWatermark) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .background(Color.Black.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            ) {
                Text(
                    text = adjustments.watermarkText,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
private fun CustomFrameDecoration(
    frame: FrameItem,
    frameColor: Color,
    photoUris: List<String>,
    selectedFilter: FilterItem,
    adjustments: AdjustmentState,
    onPhotoClick: (Int) -> Unit
) {
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(frameColor)
            .padding(if (frame.styleType == FrameStyleType.MINIMAL_EDITORIAL) 20.dp else 16.dp)
    ) {
        // Inner Photo Window
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(
                    when (frame.styleType) {
                        FrameStyleType.COTTAGECORE_OVAL -> CircleShape
                        FrameStyleType.LOVE_NOTE_HEART -> HeartShape
                        FrameStyleType.DREAMY_DAY_CLOUDS -> CloudShape
                        else -> RoundedCornerShape(adjustments.cornerRadiusDp.dp)
                    }
                )
                .background(Color(0xFFFAF0F5))
                .clickable { onPhotoClick(0) },
            contentAlignment = Alignment.Center
        ) {
            val primaryPhoto = photoUris.firstOrNull()
            if (!primaryPhoto.isNullOrEmpty()) {
                PhotoDisplayWithEffects(
                    photoUri = primaryPhoto,
                    filter = selectedFilter,
                    adjustments = adjustments
                )
            } else {
                EmptyPhotoPlaceholder()
            }
        }

        // Decorative Elements Over Frame
        when (frame.styleType) {
            FrameStyleType.LAVENDER_DREAM_3D -> {
                // If drawable exists, show ornamental corner accents
                Box(modifier = Modifier.fillMaxSize()) {
                    Text("🌸", modifier = Modifier.align(Alignment.TopStart).padding(6.dp), fontSize = 20.sp)
                    Text("🌿", modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp), fontSize = 24.sp)
                    Text("✨", modifier = Modifier.align(Alignment.TopEnd).padding(8.dp), fontSize = 18.sp)
                    Text("🌸", modifier = Modifier.align(Alignment.BottomStart).padding(8.dp), fontSize = 18.sp)
                }
            }
            FrameStyleType.LOVE_NOTE_HEART -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.8f),
                        modifier = Modifier.align(Alignment.TopEnd).padding(12.dp).size(24.dp)
                    )
                    Text("💕", modifier = Modifier.align(Alignment.BottomStart).padding(12.dp), fontSize = 22.sp)
                }
            }
            FrameStyleType.Y2K_CHROME_HEARTS -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    Text("✨", modifier = Modifier.align(Alignment.TopStart).padding(8.dp), fontSize = 22.sp)
                    Text("💖", modifier = Modifier.align(Alignment.TopEnd).padding(8.dp), fontSize = 20.sp)
                    Text("💫", modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp), fontSize = 22.sp)
                }
            }
            FrameStyleType.SCRAPBOOK_BOWS -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    Text("🎀", modifier = Modifier.align(Alignment.TopStart).padding(4.dp), fontSize = 24.sp)
                    Text("🎀", modifier = Modifier.align(Alignment.TopEnd).padding(4.dp), fontSize = 24.sp)
                }
            }
            FrameStyleType.PASTEL_STARS -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    Text("⭐", modifier = Modifier.align(Alignment.TopStart).padding(8.dp), fontSize = 20.sp)
                    Text("✨", modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp), fontSize = 22.sp)
                }
            }
            else -> {}
        }
    }
}

@Composable
private fun FilmStripLayout(
    frameColor: Color,
    photoUris: List<String>,
    selectedFilter: FilterItem,
    adjustments: AdjustmentState,
    onPhotoClick: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E1A29))
    ) {
        // Left Sprockets
        SprocketColumn()

        // Central Photo Slots
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(vertical = 12.dp, horizontal = 4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val count = 3
            for (i in 0 until count) {
                val uri = photoUris.getOrNull(i)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF2A2538))
                        .clickable { onPhotoClick(i) },
                    contentAlignment = Alignment.Center
                ) {
                    if (!uri.isNullOrEmpty()) {
                        PhotoDisplayWithEffects(photoUri = uri, filter = selectedFilter, adjustments = adjustments)
                    } else {
                        Text("Photo ${i + 1}", color = Color.White.copy(alpha = 0.5f), fontSize = 12.sp)
                    }
                }
            }
        }

        // Right Sprockets
        SprocketColumn()
    }
}

@Composable
private fun SprocketColumn() {
    Column(
        modifier = Modifier
            .width(20.dp)
            .fillMaxHeight()
            .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        repeat(8) {
            Box(
                modifier = Modifier
                    .size(width = 10.dp, height = 14.dp)
                    .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(3.dp))
            )
        }
    }
}

@Composable
private fun PolaroidLayout(
    frameColor: Color,
    photoUri: String?,
    selectedFilter: FilterItem,
    adjustments: AdjustmentState,
    onPhotoClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(frameColor)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFFAF0F5))
                .clickable { onPhotoClick() },
            contentAlignment = Alignment.Center
        ) {
            if (!photoUri.isNullOrEmpty()) {
                PhotoDisplayWithEffects(photoUri = photoUri, filter = selectedFilter, adjustments = adjustments)
            } else {
                EmptyPhotoPlaceholder()
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Loveboth Moments ♡",
            fontFamily = FontFamily.Cursive,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4A0E2E)
        )
    }
}

@Composable
private fun PhotoDisplayWithEffects(
    photoUri: String,
    filter: FilterItem,
    adjustments: AdjustmentState
) {
    Box(modifier = Modifier.fillMaxSize()) {
        AsyncImage(
            model = photoUri,
            contentDescription = "User Photo",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Overlay Filter tint if applicable
        if (filter.overlayColorHex != null) {
            val color = filter.overlayColorHex.toComposeColor(Color.Transparent)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color)
            )
        }
    }
}

@Composable
private fun EmptyPhotoPlaceholder() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("📸", fontSize = 36.sp)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            "Tap to add photo",
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF4A0E2E).copy(alpha = 0.6f)
        )
    }
}

@Composable
private fun StickerOverlayView(
    sticker: StickerItem,
    onRemove: () -> Unit
) {
    var offsetX by remember { mutableFloatStateOf(sticker.xRatio) }
    var offsetY by remember { mutableFloatStateOf(sticker.yRatio) }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .align(
                    androidx.compose.ui.BiasAlignment(
                        horizontalBias = (offsetX * 2) - 1f,
                        verticalBias = (offsetY * 2) - 1f
                    )
                )
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, _, _ ->
                        offsetX = (offsetX + pan.x / size.width).coerceIn(0.1f, 0.9f)
                        offsetY = (offsetY + pan.y / size.height).coerceIn(0.1f, 0.9f)
                    }
                }
                .background(Color.White.copy(alpha = 0.3f), CircleShape)
                .padding(4.dp),
            contentAlignment = Alignment.TopEnd
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (sticker.isCustomImage && !sticker.imageUri.isNullOrEmpty()) {
                    coil.compose.AsyncImage(
                        model = sticker.imageUri,
                        contentDescription = "Custom Sticker",
                        modifier = Modifier.size(54.dp),
                        contentScale = androidx.compose.ui.layout.ContentScale.Fit
                    )
                } else {
                    Text(
                        text = sticker.emojiOrIcon,
                        fontSize = 32.sp
                    )
                }
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .background(Color.Red, CircleShape)
                        .clickable { onRemove() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Remove",
                        tint = Color.White,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun TextOverlayView(
    textOverlay: TextOverlayItem,
    onRemove: () -> Unit
) {
    var offsetX by remember { mutableFloatStateOf(textOverlay.xRatio) }
    var offsetY by remember { mutableFloatStateOf(textOverlay.yRatio) }

    val textColor = textOverlay.colorHex.toComposeColor(Color.Black)
    val bgColor = textOverlay.bgHex.toComposeColor(Color.White)

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .align(
                    androidx.compose.ui.BiasAlignment(
                        horizontalBias = (offsetX * 2) - 1f,
                        verticalBias = (offsetY * 2) - 1f
                    )
                )
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, _, _ ->
                        offsetX = (offsetX + pan.x / size.width).coerceIn(0.1f, 0.9f)
                        offsetY = (offsetY + pan.y / size.height).coerceIn(0.1f, 0.9f)
                    }
                }
                .shadow(4.dp, RoundedCornerShape(12.dp))
                .background(bgColor, RoundedCornerShape(12.dp))
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = textOverlay.text,
                    color = textColor,
                    fontSize = textOverlay.fontSizeSp.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .background(Color.Gray, CircleShape)
                        .clickable { onRemove() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Remove",
                        tint = Color.White,
                        modifier = Modifier.size(10.dp)
                    )
                }
            }
        }
    }
}

// Custom Shape definitions for cutouts
val HeartShape = GenericShape { size, _ ->
    val width = size.width
    val height = size.height
    moveTo(width / 2f, height * 0.8f)
    cubicTo(width * 0.1f, height * 0.5f, 0f, height * 0.25f, width * 0.25f, height * 0.1f)
    cubicTo(width * 0.4f, 0f, width / 2f, height * 0.2f, width / 2f, height * 0.25f)
    cubicTo(width / 2f, height * 0.2f, width * 0.6f, 0f, width * 0.75f, height * 0.1f)
    cubicTo(width, height * 0.25f, width * 0.9f, height * 0.5f, width / 2f, height * 0.8f)
    close()
}

val CloudShape = GenericShape { size, _ ->
    val w = size.width
    val h = size.height
    moveTo(w * 0.2f, h * 0.7f)
    cubicTo(0f, h * 0.7f, 0f, h * 0.4f, w * 0.25f, h * 0.35f)
    cubicTo(w * 0.2f, h * 0.1f, w * 0.5f, 0f, w * 0.65f, h * 0.25f)
    cubicTo(w * 0.85f, h * 0.15f, w, h * 0.4f, w * 0.85f, h * 0.7f)
    cubicTo(w, h * 0.9f, w * 0.7f, h, w * 0.5f, h)
    cubicTo(w * 0.3f, h, w * 0.15f, h * 0.95f, w * 0.2f, h * 0.7f)
    close()
}
