package com.siddhartha.portfolio.ui.theme

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.siddhartha.portfolio.ui.navigation.Screen
import kotlinx.coroutines.launch

// --- Glass Background ---
@Composable
fun GlassBackground(
    isDarkTheme: Boolean,
    content: @Composable BoxScope.() -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "background_animation")
    
    // Animate gradient positions for a "liquid" feel
    val offset1 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "offset1"
    )
    
    val offset2 by infiniteTransition.animateFloat(
        initialValue = 1000f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(25000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "offset2"
    )

    val bgColors = if (isDarkTheme) {
        listOf(
            Color(0xFF0F172A), // Slate 900
            Color(0xFF1E1B4B), // Indigo 950
            Color(0xFF020617)  // Slate 950
        )
    } else {
        listOf(
            Color(0xFFF0F9FF), // Sky 50
            Color(0xFFE0F2FE), // Sky 100
            Color(0xFFF8FAFC)  // Slate 50
        )
    }

    val orb1Color = if (isDarkTheme) Sky600.copy(alpha = 0.15f) else Sky600.copy(alpha = 0.1f)
    val orb2Color = if (isDarkTheme) Violet400.copy(alpha = 0.15f) else Violet400.copy(alpha = 0.1f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = bgColors,
                    center = Offset.Unspecified,
                    radius = 2500f
                )
            )
    ) {
        // Animated Orbs/Blobs
        Box(
            modifier = Modifier
                .offset(x = offset1.dp, y = (offset2 * 0.5f).dp)
                .size(400.dp)
                .blur(100.dp)
                .background(orb1Color, shape = RoundedCornerShape(100))
        )
        Box(
            modifier = Modifier
                .offset(x = (offset2 * 0.8f).dp, y = offset1.dp)
                .size(300.dp)
                .blur(80.dp)
                .background(orb2Color, shape = RoundedCornerShape(100))
        )

        content()
    }
}



// --- Glass Drawer ---
@Composable
fun GlassDrawerContent(
    navController: NavController,
    currentRoute: String?,
    isDarkTheme: Boolean,
    onThemeToggle: (Boolean) -> Unit,
    closeDrawer: () -> Unit,
    drawerItems: List<Pair<Screen, String>>
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(300.dp)
            .background(
                brush = Brush.horizontalGradient(
                    colors = if (isDarkTheme) {
                        listOf(
                            Color(0xFF0F172A).copy(alpha = 0.95f),
                            Color(0xFF1E1B4B).copy(alpha = 0.9f)
                        )
                    } else {
                        listOf(
                            Color(0xFFF0F9FF).copy(alpha = 0.95f),
                            Color(0xFFE0F2FE).copy(alpha = 0.9f)
                        )
                    }
                )
            )
            .padding(24.dp)
            .statusBarsPadding()
    ) {
        // Drawer Header
        androidx.compose.foundation.Image(
            painter = androidx.compose.ui.res.painterResource(id = com.siddhartha.portfolio.R.drawable.profile),
            contentDescription = "Profile Picture",
            modifier = Modifier
                .size(80.dp)
                .clip(androidx.compose.foundation.shape.CircleShape)
                .border(2.dp, Sky600, androidx.compose.foundation.shape.CircleShape),
            contentScale = androidx.compose.ui.layout.ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Siddhartha Chivukula",
            fontSize = 20.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            color = if (isDarkTheme) Color.White else Color(0xFF0F172A)
        )
        Text(
            text = "Software Developer",
            fontSize = 14.sp,
            color = if (isDarkTheme) Color.White.copy(alpha = 0.7f) else Color(0xFF475569)
        )
        
        Spacer(modifier = Modifier.height(32.dp))

        // Theme Toggle
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onThemeToggle(!isDarkTheme) }
                .padding(vertical = 8.dp)
        ) {
            Text(
                text = if (isDarkTheme) "🌙 Dark Mode" else "☀️ Light Mode",
                fontSize = 16.sp,
                color = if (isDarkTheme) Color.White else Color(0xFF0F172A),
                modifier = Modifier.weight(1f)
            )
            Switch(
                checked = isDarkTheme,
                onCheckedChange = onThemeToggle,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Sky600,
                    checkedTrackColor = Sky600.copy(alpha = 0.2f),
                    uncheckedThumbColor = Color.Gray,
                    uncheckedTrackColor = Color.LightGray
                )
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Navigation Items
        // Navigation Items
        drawerItems.forEach { (screen, label) ->
            DrawerItem(label, screen.route, currentRoute, navController, isDarkTheme, closeDrawer)
        }
    }
}

@Composable
private fun DrawerItem(
    label: String,
    route: String,
    currentRoute: String?,
    navController: NavController,
    isDarkTheme: Boolean,
    closeDrawer: () -> Unit
) {
    val isSelected = currentRoute == route
    val textColor = if (isSelected) Sky600 else if (isDarkTheme) Color.White.copy(alpha = 0.8f) else Color(0xFF334155)
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (isSelected) Sky600.copy(alpha = 0.2f) else Color.Transparent
            )
            .clickable {
                navController.navigate(route) {
                    popUpTo(Screen.Home.route) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
                closeDrawer()
            }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 18.sp,
            color = textColor,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
