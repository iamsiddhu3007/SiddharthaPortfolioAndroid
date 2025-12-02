package com.siddhartha.portfolio.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.siddhartha.portfolio.ui.theme.Sky600
import com.siddhartha.portfolio.ui.theme.Violet400

@Composable
fun GradientText(
    text: String,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 32.sp,
    fontWeight: FontWeight = FontWeight.Bold,
    style: TextStyle = MaterialTheme.typography.displaySmall
) {
    Text(
        text = text,
        fontSize = fontSize,
        fontWeight = fontWeight,
        style = style.copy(
            brush = Brush.linearGradient(
                colors = listOf(Sky600, Violet400)
            )
        ),
        modifier = modifier
    )
}
