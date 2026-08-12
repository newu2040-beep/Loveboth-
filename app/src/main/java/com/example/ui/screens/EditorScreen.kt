package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AdjustmentState
import com.example.model.AspectRatioOption
import com.example.model.DefaultData
import com.example.model.FilterItem
import com.example.ui.components.FrameCanvas
import com.example.ui.theme.LovebothPink
import com.example.ui.theme.toComposeColor
import com.example.ui.viewmodel.LovebothViewModel

@Composable
fun EditorScreen(
    viewModel: LovebothViewModel,
    onBack: () -> Unit,
    onExport: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedFrame by viewModel.selectedFrame.collectAsState()
    val frameColorHex by viewModel.selectedFrameColorHex.collectAsState()
    val selectedRatio by viewModel.selectedAspectRatio.collectAsState()
    val photos by viewModel.photos.collectAsState()
    val selectedFilter by viewModel.selectedFilter.collectAsState()
    val adjustments by viewModel.adjustments.collectAsState()
    val stickers by viewModel.stickers.collectAsState()
    val textOverlays by viewModel.textOverlays.collectAsState()

    var activeTab by remember { mutableIntStateOf(0) } // 0: Photos, 1: Frames, 2: Ratios, 3: Filters, 4: Adjustments, 5: Stickers, 6: Text
    var showTextDialog by remember { mutableStateOf(false) }
    var newTextValue by remember { mutableStateOf("") }

    // System Photo Picker Launchers
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickMultipleVisualMedia()
    ) { uris ->
        if (uris.isNotEmpty()) {
            viewModel.setPhotos(uris.map { it.toString() })
        }
    }

    val singlePhotoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        uri?.let { viewModel.addPhoto(it.toString()) }
    }

    val stickerPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        uri?.let {
            val customSticker = com.example.model.StickerItem(
                id = "custom_${System.currentTimeMillis()}",
                emojiOrIcon = "🖼️",
                category = "Custom",
                isCustomImage = true,
                imageUri = it.toString()
            )
            viewModel.addSticker(customSticker)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top Action Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(40.dp)
                    .shadow(2.dp, CircleShape)
                    .background(MaterialTheme.colorScheme.surface, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Outlined.ArrowBack,
                    contentDescription = "Back",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }

            Text(
                text = "Frame Studio",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Add Photo from Gallery Button
                IconButton(
                    onClick = {
                        photoPickerLauncher.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    modifier = Modifier
                        .size(40.dp)
                        .shadow(2.dp, CircleShape)
                        .background(MaterialTheme.colorScheme.surface, CircleShape)
                        .testTag("gallery_picker_btn")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.PhotoLibrary,
                        contentDescription = "Pick Photos",
                        tint = LovebothPink
                    )
                }

                Button(
                    onClick = onExport,
                    colors = ButtonDefaults.buttonColors(containerColor = LovebothPink),
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    modifier = Modifier.testTag("editor_export_btn")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Download,
                        contentDescription = "Export",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Save", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }

        // Live Editor Preview Canvas Area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            FrameCanvas(
                frame = selectedFrame,
                frameColorHex = frameColorHex,
                aspectRatio = selectedRatio.ratio,
                isStrip = selectedRatio.isStrip,
                isPolaroid = selectedRatio.isPolaroid,
                photoUris = photos,
                selectedFilter = selectedFilter,
                adjustments = adjustments,
                stickers = stickers,
                textOverlays = textOverlays,
                onPhotoClick = { index ->
                    singlePhotoPickerLauncher.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                onRemoveSticker = { id -> viewModel.removeSticker(id) },
                onRemoveText = { id -> viewModel.removeTextOverlay(id) },
                modifier = Modifier.fillMaxSize()
            )
        }

        // Tool Mode Selection Tabs Header (Scrollable LazyRow so labels never cut off)
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(vertical = 8.dp, horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { EditorTabItem("Photos", Icons.Outlined.PhotoLibrary, activeTab == 0) { activeTab = 0 } }
            item { EditorTabItem("Frame", Icons.Default.CropSquare, activeTab == 1) { activeTab = 1 } }
            item { EditorTabItem("Ratio", Icons.Default.AspectRatio, activeTab == 2) { activeTab = 2 } }
            item { EditorTabItem("Filter", Icons.Default.AutoFixHigh, activeTab == 3) { activeTab = 3 } }
            item { EditorTabItem("Adjust", Icons.Outlined.Tune, activeTab == 4) { activeTab = 4 } }
            item { EditorTabItem("Stickers", Icons.Default.AutoAwesome, activeTab == 5) { activeTab = 5 } }
            item { EditorTabItem("Text", Icons.Default.Title, activeTab == 6) { showTextDialog = true } }
        }

        Divider(color = MaterialTheme.colorScheme.primaryContainer)

        // Sub-Controls Panel
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 140.dp, max = 175.dp)
                .background(MaterialTheme.colorScheme.surface)
                .padding(14.dp)
        ) {
            when (activeTab) {
                0 -> { // Photos selection from gallery
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Photos (${photos.size})", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            Button(
                                onClick = {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = LovebothPink),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Text("+ Select Gallery Photos", fontSize = 12.sp, color = Color.White)
                            }
                        }

                        if (photos.isEmpty()) {
                            Text(
                                "No photos selected yet. Tap above to pick real photos from your phone gallery!",
                                fontSize = 12.sp,
                                color = Color(0xFFA67C8F)
                            )
                        } else {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(photos.size) { idx ->
                                    val uri = photos[idx]
                                    Box(
                                        modifier = Modifier
                                            .size(60.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .border(2.dp, LovebothPink, RoundedCornerShape(12.dp))
                                    ) {
                                        coil.compose.AsyncImage(
                                            model = uri,
                                            contentDescription = "Photo $idx",
                                            modifier = Modifier.fillMaxSize(),
                                            contentScale = androidx.compose.ui.layout.ContentScale.Crop
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                1 -> { // Frames & Colors
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(DefaultData.SAMPLE_FRAMES) { item ->
                                val isSel = item.id == selectedFrame.id
                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(item.defaultColorHex.toComposeColor(Color.LightGray))
                                        .border(
                                            width = if (isSel) 3.dp else 0.dp,
                                            color = if (isSel) LovebothPink else Color.Transparent,
                                            shape = RoundedCornerShape(14.dp)
                                        )
                                        .clickable { viewModel.selectFrame(item) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(item.title.take(3), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                }
                            }
                        }

                        // Colors palette
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(selectedFrame.availableColorHexes) { hex ->
                                val isSel = hex.equals(frameColorHex, ignoreCase = true)
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .shadow(2.dp, CircleShape)
                                        .background(hex.toComposeColor(Color.Gray), CircleShape)
                                        .border(if (isSel) 2.dp else 0.dp, LovebothPink, CircleShape)
                                        .clickable { viewModel.selectFrameColor(hex) }
                                )
                            }
                        }
                    }
                }
                2 -> { // Ratios
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(DefaultData.ASPECT_RATIOS) { option ->
                            val isSel = option.name == selectedRatio.name
                            Box(
                                modifier = Modifier
                                    .height(44.dp)
                                    .clip(RoundedCornerShape(22.dp))
                                    .background(if (isSel) LovebothPink else MaterialTheme.colorScheme.surfaceVariant)
                                    .clickable { viewModel.selectAspectRatio(option) }
                                    .padding(horizontal = 16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = option.name,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSel) Color.White else MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }
                }
                3 -> { // Filters
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(DefaultData.FILTERS) { filter ->
                            val isSel = filter.id == selectedFilter.id
                            Box(
                                modifier = Modifier
                                    .size(width = 70.dp, height = 80.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (isSel) LovebothPink else MaterialTheme.colorScheme.surfaceVariant)
                                    .clickable { viewModel.selectFilter(filter) }
                                    .padding(6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("✨", fontSize = 20.sp)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = filter.name,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = if (isSel) Color.White else MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                        }
                    }
                }
                4 -> { // Adjustment Controls
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Corner Radius Tool
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Rounded Corners", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Text("${adjustments.cornerRadiusDp.toInt()} dp", fontSize = 12.sp, color = LovebothPink)
                        }
                        Slider(
                            value = adjustments.cornerRadiusDp,
                            onValueChange = { viewModel.updateAdjustments(adjustments.copy(cornerRadiusDp = it)) },
                            valueRange = 0f..36f,
                            colors = SliderDefaults.colors(thumbColor = LovebothPink, activeTrackColor = LovebothPink)
                        )

                        // Brightness
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Brightness", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Text("${adjustments.brightness.toInt()}", fontSize = 12.sp, color = LovebothPink)
                        }
                        Slider(
                            value = adjustments.brightness,
                            onValueChange = { viewModel.updateAdjustments(adjustments.copy(brightness = it)) },
                            valueRange = -50f..50f,
                            colors = SliderDefaults.colors(thumbColor = LovebothPink, activeTrackColor = LovebothPink)
                        )

                        // Contrast
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Contrast", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Text("${adjustments.contrast.toInt()}", fontSize = 12.sp, color = LovebothPink)
                        }
                        Slider(
                            value = adjustments.contrast,
                            onValueChange = { viewModel.updateAdjustments(adjustments.copy(contrast = it)) },
                            valueRange = -50f..50f,
                            colors = SliderDefaults.colors(thumbColor = LovebothPink, activeTrackColor = LovebothPink)
                        )

                        // Vignette
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Vignette Effect", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Text("${adjustments.vignette.toInt()}%", fontSize = 12.sp, color = LovebothPink)
                        }
                        Slider(
                            value = adjustments.vignette,
                            onValueChange = { viewModel.updateAdjustments(adjustments.copy(vignette = it)) },
                            valueRange = 0f..100f,
                            colors = SliderDefaults.colors(thumbColor = LovebothPink, activeTrackColor = LovebothPink)
                        )

                        // Watermark Stamp
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Aesthetic Watermark", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Switch(
                                checked = adjustments.showWatermark,
                                onCheckedChange = { viewModel.updateAdjustments(adjustments.copy(showWatermark = it)) },
                                colors = SwitchDefaults.colors(checkedThumbColor = LovebothPink, checkedTrackColor = LovebothPink.copy(alpha = 0.3f))
                            )
                        }
                    }
                }
                5 -> { // Stickers Picker with Device Import
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Custom Sticker Import Button
                        item {
                            Button(
                                onClick = {
                                    stickerPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                shape = RoundedCornerShape(20.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = LovebothPink),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Import",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Import Sticker", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }

                        // Default Presets
                        items(DefaultData.STICKERS) { sticker ->
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .shadow(2.dp, CircleShape)
                                    .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
                                    .clickable { viewModel.addSticker(sticker) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(sticker.emojiOrIcon, fontSize = 26.sp)
                            }
                        }
                    }
                }
            }
        }
    }

    // Add Text Dialog
    if (showTextDialog) {
        AlertDialog(
            onDismissRequest = { showTextDialog = false },
            title = { Text("Add Text Decoration", fontWeight = FontWeight.Bold) },
            text = {
                OutlinedTextField(
                    value = newTextValue,
                    onValueChange = { newTextValue = it },
                    placeholder = { Text("Enter caption e.g. Cute Day ♡") },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.addTextOverlay(newTextValue)
                        newTextValue = ""
                        showTextDialog = false
                    }
                ) {
                    Text("Add", fontWeight = FontWeight.Bold, color = LovebothPink)
                }
            },
            dismissButton = {
                TextButton(onClick = { showTextDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun EditorTabItem(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (isSelected) LovebothPink else Color.Gray,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) LovebothPink else Color.Gray
        )
    }
}
