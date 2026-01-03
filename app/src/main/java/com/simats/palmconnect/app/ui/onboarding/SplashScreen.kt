package com.simats.palmconnect.app.ui.onboarding

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.simats.palmconnect.app.R
import com.simats.palmconnect.app.ui.theme.PalmConnectTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    val scale = remember { Animatable(0f) }
    val contentAlpha = remember { Animatable(0f) }
    val rotation = remember { Animatable(0f) }

    LaunchedEffect(key1 = true) {
        launch {
            scale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = 0.6f,
                    stiffness = 100f
                )
            )
        }
        launch {
            delay(200L)
            contentAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 800)
            )
        }
        launch {
            rotation.animateTo(
                targetValue = 360f,
                animationSpec = tween(durationMillis = 2000)
            )
        }
        delay(3000L)
        onTimeout()
    }

    val contentColor = Color.White
    val backgroundBrush = remember {
        Brush.radialGradient(
            colors = listOf(
                Color(0xFF38761D),
                Color(0xFF2A5B14)
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush),
        contentAlignment = Alignment.Center
    ) {
        val arcColor = contentColor.copy(alpha = 0.1f)
        Canvas(modifier = Modifier.fillMaxSize().alpha(contentAlpha.value)) {
            val path = Path().apply {
                moveTo(size.width * -0.5f, size.height * 0.5f)
                cubicTo(
                    x1 = size.width * 0.1f, y1 = size.height * 0.3f,
                    x2 = size.width * 0.9f, y2 = size.height * 0.3f,
                    x3 = size.width * 1.5f, y3 = size.height * 0.5f
                )
                lineTo(size.width * 1.5f, size.height * 1.5f)
                lineTo(size.width * -0.5f, size.height * 1.5f)
                close()
            }
            drawPath(path, color = arcColor)
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(Modifier.weight(0.4f))
            // Logo
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .scale(scale.value)
                    .clip(CircleShape)
                    .background(contentColor.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Eco,
                    contentDescription = stringResource(id = R.string.logo),
                    tint = contentColor,
                    modifier = Modifier.size(60.dp).rotate(rotation.value)
                )
            }
            Spacer(Modifier.height(24.dp))

            Column(
                modifier = Modifier.alpha(contentAlpha.value),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "PalmConnect",
                    color = contentColor,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Empowering India's Oil Palm Farmers",
                    color = contentColor.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Spacer(Modifier.weight(0.6f))

            CircularProgressIndicator(
                color = contentColor,
                modifier = Modifier
                    .padding(bottom = 64.dp)
                    .alpha(contentAlpha.value)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    PalmConnectTheme {
        SplashScreen {}
    }
}
