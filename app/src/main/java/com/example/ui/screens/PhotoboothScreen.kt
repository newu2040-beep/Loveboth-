package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.FlashOn
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.theme.LovebothPink
import com.example.ui.viewmodel.LovebothViewModel
import kotlinx.coroutines.delay

@Composable
fun PhotoboothScreen(
    viewModel: LovebothViewModel,
    onBack: () -> Unit,
    onFinishSequence: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shotsCount by viewModel.photoboothShotsCount.collectAsState()
    val capturedPhotos by viewModel.photoboothCapturedPhotos.collectAsState()

    var isCapturingSequence by remember { mutableStateOf(false) }
    var countdownValue by remember { mutableIntStateOf(3) }
    var flashVisible by remember { mutableStateOf(false) }

    // Gallery Photo Picker Launcher
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickMultipleVisualMedia()
    ) { uris ->
        if (uris.isNotEmpty()) {
            uris.forEach { uri ->
                viewModel.addPhotoboothShot(uri.toString())
            }
        }
    }

    // Countdown timer logic
    LaunchedEffect(isCapturingSequence) {
        if (isCapturingSequence) {
            while (capturedPhotos.size < shotsCount) {
                for (c in 3 downTo 1) {
                    countdownValue = c
                    delay(1000)
                }
                // Trigger camera shot simulation
                flashVisible = true
                delay(150)
                flashVisible = false

                viewModel.addPhotoboothShot("https://picsum.photos/400/500?random=${capturedPhotos.size + 10}")
                delay(800)
            }
            isCapturingSequence = false
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(Color(0xFF12111A))
    ) {
        // Top Controls Bar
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
                    .size(42.dp)
                    .background(Color.Black.copy(alpha = 0.5f), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Outlined.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }

            // Shot count selector (3 / 4 / 6)
            Row(
                modifier = Modifier
                    .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                    .padding(4.dp)
            ) {
                listOf(3, 4, 6).forEach { num ->
                    val selected = num == shotsCount
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (selected) LovebothPink else Color.Transparent)
                            .clickable { viewModel.setPhotoboothShots(num) }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "$num Shots",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            // Gallery Import button
            IconButton(
                onClick = {
                    photoPickerLauncher.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                modifier = Modifier
                    .size(42.dp)
                    .background(Color.Black.copy(alpha = 0.5f), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Outlined.PhotoLibrary,
                    contentDescription = "Pick Photos",
                    tint = LovebothPink
                )
            }
        }

        // Camera Viewfinder Box (Flexible weight)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(12.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.loveboth_banner_3d),
                contentDescription = "Camera Feed",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Viewfinder Grid Overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(24.dp))
            )

            // Countdown Overlay Text
            if (isCapturingSequence && countdownValue > 0) {
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .background(Color.Black.copy(alpha = 0.6f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$countdownValue",
                        fontSize = 54.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // Camera Flash Whiteout
            if (flashVisible) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White)
                )
            }
        }

        // Bottom Controls Container
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            color = Color(0xFF1E1C28)
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .navigationBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Live Shot Thumbnails Strip
                if (capturedPhotos.isNotEmpty()) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(capturedPhotos) { photoUri ->
                            Box(
                                modifier = Modifier
                                    .size(width = 54.dp, height = 68.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .border(2.dp, LovebothPink, RoundedCornerShape(12.dp))
                            ) {
                                AsyncImage(
                                    model = photoUri,
                                    contentDescription = "Shot",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                    }
                }

                // Shutter Button Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { viewModel.resetPhotobooth() },
                        enabled = capturedPhotos.isNotEmpty()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Retake All",
                            tint = if (capturedPhotos.isNotEmpty()) Color.White else Color.Gray,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    // Large Shutter Trigger Button
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .shadow(8.dp, CircleShape)
                            .background(Color.White, CircleShape)
                            .border(4.dp, LovebothPink, CircleShape)
                            .clickable(enabled = !isCapturingSequence && capturedPhotos.size < shotsCount) {
                                isCapturingSequence = true
                            }
                            .testTag("shutter_button")
                            .padding(6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(LovebothPink, CircleShape)
                        )
                    }

                    IconButton(
                        onClick = {
                            viewModel.setPhotos(capturedPhotos)
                            onFinishSequence()
                        },
                        enabled = capturedPhotos.isNotEmpty()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Finish Photobooth",
                            tint = if (capturedPhotos.isNotEmpty()) LovebothPink else Color.Gray,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                Text(
                    text = if (capturedPhotos.size >= shotsCount) "Ready! Tap ✓ to customize frames" else "${capturedPhotos.size} / $shotsCount shots captured",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.7f),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
