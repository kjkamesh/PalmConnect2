package com.simats.palmconnect.app.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.palmconnect.app.R

@Composable
fun WelcomeScreen(userName: String, onGoToDashboard: () -> Unit) {
    val initials = userName.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString("")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F5F2))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(Color.LightGray.copy(alpha = 0.5f)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = initials, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Welcome, $userName",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Text(
            text = "Your farm dashboard is ready",
            color = Color.Gray,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(32.dp))
        WelcomeCard(
            title = stringResource(id = R.string.profile_completed),
            subtitle = stringResource(id = R.string.all_details_verified),
            icon = Icons.Default.Check,
            iconColor = Color(0xFF38761D)
        )
        Spacer(modifier = Modifier.height(16.dp))
        WelcomeCard(
            title = stringResource(id = R.string.next_advisory),
            subtitle = stringResource(id = R.string.fertilizer_due),
            icon = painterResource(id = R.drawable.ic_onboarding_1),
            iconColor = Color(0xFF38761D)
        )
        Spacer(modifier = Modifier.height(16.dp))
        WelcomeCard(
            title = stringResource(id = R.string.free_plan),
            subtitle = stringResource(id = R.string.basic_features_active),
            icon = Icons.Default.WorkspacePremium,
            iconColor = Color(0xFFFFA000),
            showUpgrade = true
        )
        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = onGoToDashboard,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38761D))
        ) {
            Text(stringResource(id = R.string.go_to_dashboard), fontSize = 18.sp)
        }
    }
}

@Composable
fun WelcomeCard(
    title: String,
    subtitle: String,
    icon: Any,
    iconColor: Color,
    showUpgrade: Boolean = false
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconColor.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                when (icon) {
                    is ImageVector -> Icon(imageVector = icon, contentDescription = null, tint = iconColor)
                    is Painter -> Icon(painter = icon, contentDescription = null, tint = iconColor)
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = subtitle, color = Color.Gray, fontSize = 14.sp)
                    if (showUpgrade) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(modifier = Modifier
                            .background(Color(0xFFFFA000), shape = RoundedCornerShape(4.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)) {
                            Text(stringResource(id = R.string.upgrade), color = Color.White, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen(userName = "John Doe", onGoToDashboard = {})
}
