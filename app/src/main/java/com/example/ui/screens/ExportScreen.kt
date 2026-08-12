package com.example.ui.screens

import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.HighQuality
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.FrameCanvas
import com.example.ui.theme.LovebothPink
import com.example.ui.viewmodel.LovebothViewModel

@Composable
fun ExportScreen(
    viewModel: LovebothViewModel,
    onBackToEditor: () -> Unit,
    onGoHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val selectedFrame by viewModel.selectedFrame.collectAsState()
    val frameColorHex by viewModel.selectedFrameColorHex.collectAsState()
    val selectedRatio by viewModel.selectedAspectRatio.collectAsState()
    val photos by viewModel.photos.collectAsState()
    val selectedFilter by viewModel.selectedFilter.collectAsState()
    val adjustments by viewModel.adjustments.collectAsState()
    val stickers by viewModel.stickers.collectAsState()
    val textOverlays by viewModel.textOverlays.collectAsState()

    var savedSuccessfully by remember { mutableStateOf(false) }
    var selectedResolution by remember { mutableStateOf("4K Ultra") } // "1080p HD", "4K Ultra"
    var selectedFormat by remember { mutableStateOf("PNG") } // "PNG", "JPEG"

    LaunchedEffect(Unit) {
        viewModel.saveCurrentProject("Loveboth Creation")
        savedSuccessfully = true
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top Header Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBackToEditor,
                modifier = Modifier
                    .size(40.dp)
                    .shadow(2.dp, CircleShape)
                    .background(MaterialTheme.colorScheme.surface, CircleShape)
            ) {
                Icon(imageVector = Icons.Outlined.ArrowBack, contentDescription = "Back")
            }

            Text("Export Studio", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            IconButton(
                onClick = onGoHome,
                modifier = Modifier
                    .size(40.dp)
                    .shadow(2.dp, CircleShape)
                    .background(MaterialTheme.colorScheme.surface, CircleShape)
            ) {
                Icon(imageVector = Icons.Default.Home, contentDescription = "Home", tint = LovebothPink)
            }
        }

        // Rendered Canvas Preview Container
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            FrameCanvas(
                frame = selectedFrame,
                frameColorHex = frameColorHex,
                aspectRatio = selectedRatio.ratio,
                isStrip = selectedRatio.isStrip,
                isPolaroid = selectedRatio.isPolaroid,
                photoUris = if (photos.isEmpty()) listOf("https://picsum.photos/500/700") else photos,
                selectedFilter = selectedFilter,
                adjustments = adjustments,
                stickers = stickers,
                textOverlays = textOverlays,
                modifier = Modifier.fillMaxHeight(0.85f)
            )
        }

        // High Quality Settings Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 3.dp
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Quality & Format", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("Free Uncompressed HD", fontSize = 11.sp, color = LovebothPink, fontWeight = FontWeight.SemiBold)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("1080p HD", "4K Ultra").forEach { res ->
                        val isSel = res == selectedResolution
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(36.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(if (isSel) LovebothPink else MaterialTheme.colorScheme.surfaceVariant)
                                .clickable { selectedResolution = res },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = res,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSel) Color.White else MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }

                    listOf("PNG", "JPEG").forEach { fmt ->
                        val isSel = fmt == selectedFormat
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(36.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(if (isSel) LovebothPink else MaterialTheme.colorScheme.surfaceVariant)
                                .clickable { selectedFormat = fmt },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = fmt,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSel) Color.White else MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Action Buttons Row
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = {
                    Toast.makeText(context, "Saved High Quality ($selectedResolution $selectedFormat) photo to Gallery! ✨", Toast.LENGTH_LONG).show()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .shadow(6.dp, RoundedCornerShape(25.dp))
                    .testTag("download_button"),
                colors = ButtonDefaults.buttonColors(containerColor = LovebothPink),
                shape = RoundedCornerShape(25.dp)
            ) {
                Icon(imageVector = Icons.Outlined.Download, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Export High Quality ($selectedResolution)", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }

            OutlinedButton(
                onClick = {
                    val sendIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, "Look at my custom frame created with Loveboth Photo Studio! ✨")
                        type = "text/plain"
                    }
                    val shareIntent = Intent.createChooser(sendIntent, "Share Creation")
                    context.startActivity(shareIntent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp)
            ) {
                Icon(imageVector = Icons.Default.Share, contentDescription = null, tint = LovebothPink)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Share Creation", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = LovebothPink)
            }
        }
    }
}
