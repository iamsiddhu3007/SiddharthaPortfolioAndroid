package com.siddhartha.portfolio.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.siddhartha.portfolio.ui.components.GlassCard
import com.siddhartha.portfolio.ui.components.GradientText
import com.siddhartha.portfolio.ui.theme.Sky600

@Composable
fun ContactScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        GradientText(
            text = "Contact Me",
            modifier = Modifier.padding(bottom = 32.dp)
        )

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                text = "Get In Touch",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Sky600
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Feel free to reach out for collaborations or just a friendly hello!",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            ContactItem("📧", "Email", "siddhartha.chivukula@example.com")
            ContactItem("🔗", "LinkedIn", "linkedin.com/in/siddhartha")
            ContactItem("🐙", "GitHub", "github.com/iamsiddhu3007")
        }
    }
    }
}

@Composable
fun ContactItem(icon: String, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = icon, fontSize = 24.sp)
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = label,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
            Text(
                text = value,
                fontSize = 16.sp,
                color = Sky600,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
