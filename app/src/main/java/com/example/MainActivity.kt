package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.model.DefaultData
import com.example.ui.screens.*
import com.example.ui.theme.LovebothPink
import com.example.ui.theme.LovebothTheme
import com.example.ui.viewmodel.LovebothViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: LovebothViewModel = viewModel()
            val themeId by viewModel.selectedThemeId.collectAsState()
            val isDarkMode by viewModel.isDarkMode.collectAsState()

            LovebothTheme(themePresetId = themeId, isDarkMode = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LovebothAppNavigation(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun LovebothAppNavigation(viewModel: LovebothViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Show bottom bar on primary tabs
    val showBottomBar = currentRoute in listOf("home", "collections", "profile")

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                LovebothBottomNavBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onCreateClick = {
                        navController.navigate("editor")
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "onboarding",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("onboarding") {
                OnboardingScreen(
                    onGetStarted = {
                        navController.navigate("home") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    }
                )
            }

            composable("home") {
                HomeScreen(
                    viewModel = viewModel,
                    onNavigateToThemes = { navController.navigate("themes") },
                    onNavigateToFrameDetail = { frame ->
                        viewModel.selectFrame(frame)
                        navController.navigate("framedetail")
                    },
                    onNavigateToCreate = { navController.navigate("editor") },
                    onNavigateToEditor = { navController.navigate("editor") },
                    onNavigateToPhotobooth = { navController.navigate("photobooth") },
                    onNavigateToCollage = { navController.navigate("collage") },
                    onNavigateToSearch = { navController.navigate("search") },
                    onNavigateToProfile = { navController.navigate("profile") }
                )
            }

            composable("framedetail") {
                val selectedFrame by viewModel.selectedFrame.collectAsState()
                FrameDetailScreen(
                    frame = selectedFrame,
                    onBack = { navController.popBackStack() },
                    onUseFrame = { frame, colorHex ->
                        viewModel.selectFrame(frame)
                        viewModel.selectFrameColor(colorHex)
                        navController.navigate("editor")
                    }
                )
            }

            composable("themes") {
                ThemesScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable("photobooth") {
                PhotoboothScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onFinishSequence = { navController.navigate("editor") }
                )
            }

            composable("editor") {
                EditorScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onExport = { navController.navigate("export") }
                )
            }

            composable("collage") {
                CollageBuilderScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onOpenInEditor = { navController.navigate("editor") }
                )
            }

            composable("collections") {
                CollectionsScreen(
                    viewModel = viewModel,
                    onNavigateToEditor = { navController.navigate("editor") }
                )
            }

            composable("profile") {
                ProfileSettingsScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigateToThemes = { navController.navigate("themes") }
                )
            }

            composable("export") {
                ExportScreen(
                    viewModel = viewModel,
                    onBackToEditor = { navController.popBackStack() },
                    onGoHome = {
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    }
                )
            }

            composable("search") {
                SearchScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onSelectFrame = { frame ->
                        viewModel.selectFrame(frame)
                        navController.navigate("framedetail")
                    }
                )
            }
        }
    }
}

@Composable
fun LovebothBottomNavBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    onCreateClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
        contentAlignment = Alignment.BottomCenter
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shadowElevation = 12.dp,
            color = MaterialTheme.colorScheme.surface
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavBarItem(
                    label = "Home",
                    icon = if (currentRoute == "home") Icons.Default.Home else Icons.Outlined.Home,
                    isSelected = currentRoute == "home",
                    onClick = { onNavigate("home") }
                )

                NavBarItem(
                    label = "Library",
                    icon = if (currentRoute == "collections") Icons.Default.AutoAwesomeMotion else Icons.Outlined.AutoAwesomeMotion,
                    isSelected = currentRoute == "collections",
                    onClick = { onNavigate("collections") }
                )

                // Placeholder space for floating center camera button
                Spacer(modifier = Modifier.width(54.dp))

                NavBarItem(
                    label = "Saved",
                    icon = if (currentRoute == "collections") Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
                    isSelected = false,
                    onClick = { onNavigate("collections") }
                )

                NavBarItem(
                    label = "Profile",
                    icon = if (currentRoute == "profile") Icons.Default.Person else Icons.Outlined.Person,
                    isSelected = currentRoute == "profile",
                    onClick = { onNavigate("profile") }
                )
            }
        }

        // Floating Center Camera Button (positioned above Surface to prevent clipping)
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-14).dp)
                .size(56.dp)
                .shadow(10.dp, CircleShape)
                .background(LovebothPink, CircleShape)
                .clickable { onCreateClick() }
                .testTag("floating_create_btn"),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.AddAPhoto,
                contentDescription = "Create",
                tint = Color.White,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Composable
private fun NavBarItem(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable { onClick() }
            .padding(6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (isSelected) LovebothPink else Color(0xFFA67C8F),
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) LovebothPink else Color(0xFFA67C8F)
        )
    }
}
