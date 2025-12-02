package com.siddhartha.portfolio.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.siddhartha.portfolio.data.PortfolioData
import com.siddhartha.portfolio.ui.components.GlassCard
import com.siddhartha.portfolio.ui.theme.Sky600
import com.siddhartha.portfolio.ui.theme.Violet400

@Composable
fun HomeScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        // Header Section
        HeaderSection()

        Spacer(modifier = Modifier.height(32.dp))

        // Stats Section
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            StatsSection()
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Recommendations Section
        Text(
            text = "Recommendations",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Sky600,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            items(PortfolioData.recommendations) { rec ->
                RecommendationCard(rec)
            }
        }
        
        // Footer
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "© 2024 Siddhartha Chivukula",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
fun HeaderSection() {
    val context = androidx.compose.ui.platform.LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 48.dp, bottom = 32.dp), // Added top padding for status bar/camera
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Profile Picture with enhanced glow
        Box(
            contentAlignment = Alignment.Center
        ) {
            // Glow effect
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .clip(androidx.compose.foundation.shape.CircleShape)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(Sky600.copy(alpha = 0.5f), Color.Transparent)
                        )
                    )
            )
            androidx.compose.foundation.Image(
                painter = androidx.compose.ui.res.painterResource(id = com.siddhartha.portfolio.R.drawable.profile),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(130.dp)
                    .clip(androidx.compose.foundation.shape.CircleShape)
                    .border(3.dp, Brush.linearGradient(listOf(Sky600, Violet400)), androidx.compose.foundation.shape.CircleShape),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Mohana Siddhartha Chivukula",
            fontSize = 36.sp, // Larger font
            fontWeight = FontWeight.Black,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.displayMedium.copy(
                brush = Brush.linearGradient(
                    colors = listOf(Sky600, Violet400)
                )
            ),
            lineHeight = 44.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Software Developer & Data Engineer",
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Graduate student at Arizona State University, building mobile apps, data pipelines, and clean CI/CD.",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            textAlign = TextAlign.Center,
            lineHeight = 24.sp,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Resume Button with Glass Effect
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(Sky600.copy(alpha = 0.2f))
                .border(1.dp, Sky600.copy(alpha = 0.5f), RoundedCornerShape(50))
                .clickable {
                    // Open Resume PDF from assets
                    try {
                        val assetManager = context.assets
                        val inputStream = assetManager.open("resume.pdf")
                        val file = java.io.File(context.cacheDir, "resume.pdf")
                        file.outputStream().use { outputStream ->
                            inputStream.copyTo(outputStream)
                        }
                        val uri = androidx.core.content.FileProvider.getUriForFile(
                            context,
                            "${context.packageName}.provider",
                            file
                        )
                        val intent = android.content.Intent(android.content.Intent.ACTION_VIEW)
                        intent.setDataAndType(uri, "application/pdf")
                        intent.flags = android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                        context.startActivity(intent)
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                .padding(horizontal = 32.dp, vertical = 16.dp)
        ) {
            Text(
                text = "View Resume",
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        // Scroll Indicator
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Scroll for more",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Icon(
                imageVector = androidx.compose.material.icons.Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
fun StatsSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        StatItem("2", "Internships")
        StatItem("11+", "Projects")
        StatItem("9+", "Certs")
        StatItem("4.0", "GPA")
    }
}

@Composable
fun StatItem(number: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = number,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Sky600
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
    }
}

@Composable
fun RecommendationCard(rec: com.siddhartha.portfolio.data.Recommendation) {
    GlassCard(
        modifier = Modifier
            .width(280.dp)
            .height(300.dp)
    ) {
        Column {
            Text(
                text = "\"",
                fontSize = 40.sp,
                color = Sky600.copy(alpha = 0.5f),
                lineHeight = 40.sp
            )
            Text(
                text = rec.text,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = rec.name, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
            Text(text = rec.title, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        }
    }
}
