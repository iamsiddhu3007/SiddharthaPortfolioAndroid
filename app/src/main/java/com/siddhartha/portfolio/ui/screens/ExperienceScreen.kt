package com.siddhartha.portfolio.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.siddhartha.portfolio.ui.components.SkillChip
import com.siddhartha.portfolio.ui.theme.Sky600
import com.siddhartha.portfolio.ui.components.ExperienceItem
import com.siddhartha.portfolio.ui.components.GradientText

@Composable
fun ExperienceScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        GradientText(
            text = "Experience",
            modifier = Modifier.padding(bottom = 24.dp)
        )

        PortfolioData.experiences.forEach { experience ->
            ExperienceItem(experience = experience)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
