package com.baccaratai.live.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.baccaratai.live.ui.theme.AppColors

/** Drawn in code: gold ring, card, and three B/T/P bars. */
@Composable
fun AppLogo(size: Dp = 88.dp) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val ring = w * 0.04f
        drawCircle(
            brush = Brush.sweepGradient(listOf(AppColors.GoldDark, AppColors.GoldLight, AppColors.Gold, AppColors.GoldDark)),
            radius = w / 2 - ring,
            style = Stroke(width = ring),
        )
        val cw = w * 0.42f
        val ch = w * 0.56f
        val left = (w - cw) / 2
        val top = (w - ch) / 2
        drawRoundRect(AppColors.SurfaceHigh, Offset(left, top), Size(cw, ch), CornerRadius(w * 0.05f))
        drawRoundRect(AppColors.Gold, Offset(left, top), Size(cw, ch), CornerRadius(w * 0.05f), style = Stroke(w * 0.02f))
        val barW = cw * 0.16f
        val base = top + ch * 0.82f
        listOf(AppColors.Banker to 0.2f, AppColors.Tie to 0.4f, AppColors.Player to 0.6f).forEachIndexed { i, (c, h) ->
            val x = left + cw * 0.2f + i * (barW + cw * 0.06f)
            drawRect(c, Offset(x, base - ch * h), Size(barW, ch * h))
        }
    }
}

@Composable
fun SectionCard(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(AppColors.Surface)
            .border(1.dp, AppColors.Outline, RoundedCornerShape(18.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) { content() }
}

enum class StatusLevel(val color: Color) { OK(AppColors.Ok), WARN(AppColors.Warn), BAD(AppColors.Bad), NEUTRAL(AppColors.TextSecondary) }

@Composable
fun StatusRow(
    label: String,
    value: String,
    level: StatusLevel,
    action: (@Composable () -> Unit)? = null,
) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Box(
            Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(level.color)
        )
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.titleMedium, color = AppColors.TextPrimary)
            Text(value, style = MaterialTheme.typography.bodySmall, color = level.color)
        }
        if (action != null) action()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackTopBar(title: String, onBack: () -> Unit) {
    TopAppBar(
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Quay lại")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = AppColors.Background,
            titleContentColor = AppColors.TextPrimary,
            navigationIconContentColor = AppColors.Gold,
        ),
    )
}
