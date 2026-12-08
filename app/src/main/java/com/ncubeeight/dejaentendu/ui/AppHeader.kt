package com.ncubeeight.dejaentendu.ui

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.ncubeeight.dejaentendu.ui.theme.AppColors

/**
 * The gradient "Déjà Entendu" header shown at the top of every screen. It
 * fills the area behind the status bar too.
 *
 * [onExampleInteractionClick] is non-null only on Home, which is the one
 * screen that offers the Example interaction button. [showFull] is Home's
 * first-launch version, with the tagline and a labelled button.
 */
@Composable
fun AppHeader(showFull: Boolean, onExampleInteractionClick: (() -> Unit)?) {
    // The gradient is dark in both themes, so the status bar needs light icons.
    val view = LocalView.current
    SideEffect {
        val window = (view.context as? Activity)?.window ?: return@SideEffect
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
    }

    val gradient = Brush.linearGradient(colors = listOf(AppColors.headerGradientStart, AppColors.headerGradientEnd))
    val surface = Modifier.fillMaxWidth().background(gradient).statusBarsPadding()

    if (showFull) {
        Column(modifier = surface, horizontalAlignment = Alignment.CenterHorizontally) {
            if (onExampleInteractionClick != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onExampleInteractionClick)
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Filled.AutoStories, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                    Text(
                        "Example interaction",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(start = 8.dp),
                    )
                }
            }
            Column(
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("Déjà Entendu", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                Text(
                    "You heard it before.\nLet's try to remember it.",
                    color = Color.White.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center,
                )
            }
        }
    } else {
        // A narrow band, leaving the space to the screen below it.
        Box(modifier = surface.heightIn(min = 52.dp), contentAlignment = Alignment.Center) {
            Text(
                "Déjà Entendu",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                // Kept clear of the button on both sides so it stays centred.
                modifier = Modifier.padding(horizontal = 56.dp, vertical = 10.dp),
            )
            if (onExampleInteractionClick != null) {
                IconButton(onClick = onExampleInteractionClick, modifier = Modifier.align(Alignment.CenterStart).padding(start = 4.dp)) {
                    Icon(Icons.Filled.AutoStories, contentDescription = "Example interaction", tint = Color.White)
                }
            }
        }
    }
}
