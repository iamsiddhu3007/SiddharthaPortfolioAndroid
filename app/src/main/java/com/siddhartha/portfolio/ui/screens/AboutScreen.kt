package com.siddhartha.portfolio.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.siddhartha.portfolio.data.PortfolioData
import com.siddhartha.portfolio.ui.components.GlassCard
import com.siddhartha.portfolio.ui.components.GradientText
import com.siddhartha.portfolio.ui.components.SkillChip

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AboutScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        GradientText(
            text = "About Me",
            modifier = Modifier.padding(bottom = 24.dp)
        )

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = PortfolioData.aboutMe,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f)
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))

        // Skill Categories
        PortfolioData.skillCategories.forEachIndexed { index, category ->
            // Staggered Animation
            androidx.compose.animation.AnimatedVisibility(
                visible = true,
                enter = androidx.compose.animation.fadeIn(
                    animationSpec = androidx.compose.animation.core.tween(durationMillis = 500, delayMillis = index * 100)
                ) + androidx.compose.animation.slideInVertically(
                    animationSpec = androidx.compose.animation.core.tween(durationMillis = 500, delayMillis = index * 100),
                    initialOffsetY = { 50 }
                )
            ) {
                Column {
                    Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                        Text(
                            text = when (category.title) {
                                "Programming" -> "💻"
                                "Libraries & Frameworks" -> "📚"
                                "Web & Databases" -> "🌐"
                                "Cloud & DevOps" -> "☁️"
                                "Tools & Platforms" -> "🛠️"
                                "Methodologies" -> "📈"
                                else -> "✨"
                            },
                            fontSize = 20.sp,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = category.title,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = com.siddhartha.portfolio.ui.theme.Sky600,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                    }
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            category.skills.forEach { skill ->
                                SkillChip(skill)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}
