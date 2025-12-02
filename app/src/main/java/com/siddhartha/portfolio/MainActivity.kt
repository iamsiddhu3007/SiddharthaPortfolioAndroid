package com.siddhartha.portfolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.siddhartha.portfolio.ui.navigation.Screen
import com.siddhartha.portfolio.ui.screens.AboutScreen
import com.siddhartha.portfolio.ui.screens.CertificationsScreen
import com.siddhartha.portfolio.ui.screens.ContactScreen
import com.siddhartha.portfolio.ui.screens.EducationScreen
import com.siddhartha.portfolio.ui.screens.ExperienceScreen
import com.siddhartha.portfolio.ui.screens.HomeScreen
import com.siddhartha.portfolio.ui.screens.ProjectsScreen
import com.siddhartha.portfolio.ui.theme.GlassBackground
import com.siddhartha.portfolio.ui.theme.GlassDrawerContent
import com.siddhartha.portfolio.ui.theme.SiddharthaAppTheme
import kotlinx.coroutines.launch

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Theme State
            var isDarkTheme by remember { mutableStateOf(true) } // Default to dark
            // Note: In a real app, save this preference to DataStore

            SiddharthaAppTheme(darkTheme = isDarkTheme) {
                val navController = rememberNavController()
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                val drawerItems = listOf(
                    Screen.Home to "Home",
                    Screen.About to "About",
                    Screen.Experience to "Experience",
                    Screen.Projects to "Projects",
                    Screen.Education to "Education", // Added Education
                    Screen.Certifications to "Certifications",
                    Screen.Contact to "Contact"
                )

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        GlassDrawerContent(
                            navController = navController,
                            currentRoute = currentRoute,
                            isDarkTheme = isDarkTheme,
                            onThemeToggle = { isDarkTheme = it },
                            closeDrawer = { scope.launch { drawerState.close() } },
                            drawerItems = drawerItems // Pass the list to GlassDrawerContent
                        )
                    }
                ) {
                    GlassBackground(isDarkTheme = isDarkTheme) {
                        Scaffold(
                            containerColor = Color.Transparent,
                            topBar = {
                                CenterAlignedTopAppBar(
                                    title = { },
                                    navigationIcon = {
                                        // Custom Glass Menu Button
                                        Box(
                                            modifier = Modifier
                                                .padding(8.dp)
                                                .size(48.dp)
                                                .clip(CircleShape)
                                                .background(Color.White.copy(alpha = 0.1f))
                                                .clickable { scope.launch { drawerState.open() } },
                                            contentAlignment = androidx.compose.ui.Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Menu,
                                                contentDescription = "Menu",
                                                tint = if (isDarkTheme) Color.White else Color(0xFF0F172A)
                                            )
                                        }
                                    },
                                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                                        containerColor = Color.Transparent
                                    )
                                )
                            }
                        ) { innerPadding ->
                            Box(modifier = Modifier.padding(innerPadding)) {
                                NavHost(
                                    navController = navController, 
                                    startDestination = Screen.Home.route,
                                    enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }) + fadeIn() },
                                    exitTransition = { slideOutHorizontally(targetOffsetX = { -1000 }) + fadeOut() },
                                    popEnterTransition = { slideInHorizontally(initialOffsetX = { -1000 }) + fadeIn() },
                                    popExitTransition = { slideOutHorizontally(targetOffsetX = { 1000 }) + fadeOut() }
                                ) {
                                    composable(Screen.Home.route) { HomeScreen(navController) }
                                    composable(Screen.About.route) { AboutScreen(navController) }
                                    composable(Screen.Experience.route) { ExperienceScreen(navController) }
                                    composable(Screen.Projects.route) { ProjectsScreen(navController) }
                                    composable(Screen.Certifications.route) {
                            CertificationsScreen(navController)
                        }
                        composable(Screen.Education.route) {
                            EducationScreen(navController)
                        }
                        composable(Screen.Contact.route) {
                            ContactScreen(navController)
                        }        }
                            }
                        }
                    }
                }
            }
        }
    }
}
