package com.simats.palmconnect.app.ui.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.EditCalendar
import androidx.compose.material.icons.outlined.Opacity
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.palmconnect.app.data.model.WeeklyTip
import com.simats.palmconnect.app.ui.common.AppBottomNavigationBar
import com.simats.palmconnect.app.ui.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    authViewModel: AuthViewModel,
    userName: String,
    userId: Int,
    currentRoute: String?,
    onHome: () -> Unit,
    onAdvisory: () -> Unit,
    onNotifications: () -> Unit,
    onInsurance: () -> Unit,
    onSchemes: () -> Unit,
    onStories: () -> Unit,
    onSettings: () -> Unit,
    onPlanner: () -> Unit,
    onUpgrade: () -> Unit,
    onProfile: () -> Unit
) {
    val dashboardData by authViewModel.dashboardData.collectAsState()
    val isPremium by authViewModel.isPremium.collectAsState()

    LaunchedEffect(userId) {
        if (userId != -1) {
            authViewModel.getDashboardData(userId)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Hello, $userName", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.Black)
                },
                actions = {
                    Button(
                        onClick = { /*TODO*/ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Color(0xFFEEEEEE))
                    ) {
                        Text("English")
                    }
                    IconButton(onClick = onNotifications) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.DarkGray)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF9F5F2)
                )
            )
        },
        bottomBar = {
            AppBottomNavigationBar(currentRoute, onHome, onAdvisory, onPlanner, onStories, onSettings)
        },
        containerColor = Color(0xFFF9F5F2)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            if (!isPremium) {
                PremiumCard(onUpgrade)
            } else {
                PremiumWelcomeCard()
            }
            Spacer(modifier = Modifier.height(24.dp))
            DashboardShortcuts(onAdvisory, onInsurance, onSchemes, onPlanner, onStories, onSettings, onProfile, onUpgrade)
            Spacer(modifier = Modifier.height(24.dp))
            WeatherCard()
            Spacer(modifier = Modifier.height(24.dp))
            dashboardData?.weeklyTip?.let {
                WeeklyTips(it)
            }
            Spacer(modifier = Modifier.height(24.dp))
            FarmerAwareness()
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun PremiumWelcomeCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF38761D)),
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = Color(0xFFFBC02D))
                Spacer(modifier = Modifier.width(8.dp))
                Text("PREMIUM ACTIVE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Welcome to Premium!", color = Color.White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PremiumCard(onUpgrade: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF38761D)),
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = Color(0xFFFBC02D))
                Spacer(modifier = Modifier.width(8.dp))
                Text("PREMIUM", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Unlock Advanced Advisory", color = Color.White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Get personalized fertilizer schedules & expert support.", color = Color.White.copy(alpha=0.8f), fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = onUpgrade) {
                Text("Upgrade Now", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            }
        }
    }
}

@Composable
fun DashboardShortcuts(
    onAdvisory: () -> Unit, 
    onInsurance: () -> Unit, 
    onSchemes: () -> Unit, 
    onPlanner: () -> Unit, 
    onStories: () -> Unit, 
    onSettings: () -> Unit, 
    onProfile: () -> Unit, 
    onUpgrade: () -> Unit
) {
    Column(modifier=Modifier.padding(horizontal = 16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            ShortcutItem(icon = Icons.Outlined.Spa, label = "Advisory", iconBackgroundColor = Color(0xFFE8F5E9), tint = Color(0xFF38761D), onClick = onAdvisory)
            ShortcutItem(icon = Icons.Outlined.EditCalendar, label = "Planner", iconBackgroundColor = Color(0xFFF5F5F5), tint = Color(0xFF757575), onClick = onPlanner)
            ShortcutItem(icon = Icons.Outlined.Description, label = "Schemes", iconBackgroundColor = Color(0xFFE3F2FD), tint = Color(0xFF1976D2), onClick = onSchemes)
            ShortcutItem(icon = Icons.Outlined.Shield, label = "Insurance", iconBackgroundColor = Color(0xFFF3E5F5), tint = Color(0xFF8E24AA), onClick = onInsurance)
        }
        Spacer(modifier = Modifier.height(20.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            ShortcutItem(icon = Icons.Outlined.People, label = "Stories", iconBackgroundColor = Color(0xFFFFF3E0), tint = Color(0xFFF57C00), onClick = onStories)
            ShortcutItem(icon = Icons.Default.WorkspacePremium, label = "Premium", iconBackgroundColor = Color(0xFFFFF9E0), tint = Color(0xFFFBC02D), onClick = onUpgrade)
            ShortcutItem(icon = Icons.Outlined.Person, label = "Profile", iconBackgroundColor = Color(0xFFE0F7FA), tint = Color(0xFF00838F), onClick = onProfile)
            ShortcutItem(icon = Icons.Outlined.Settings, label = "Settings", iconBackgroundColor = Color(0xFFECEFF1), tint = Color(0xFF455A64), onClick = onSettings)
        }
    }
}

@Composable
fun ShortcutItem(icon: ImageVector, label: String, iconBackgroundColor: Color, tint: Color, onClick: () -> Unit = {}) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable(onClick = onClick)) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(iconBackgroundColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(32.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, fontSize = 12.sp, color = Color.Black.copy(alpha = 0.7f))
    }
}

@Composable
fun WeatherCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF38761D)),
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Current Weather", color = Color.White.copy(alpha=0.8f), fontSize = 14.sp)
                    Text(buildAnnotatedString {
                        append("72")
                        withStyle(style = MaterialTheme.typography.headlineSmall.toSpanStyle()) {
                            append("°F")
                        }
                    }, color = Color.White, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
                    Text("Partly Cloudy", color = Color.White.copy(alpha=0.8f), fontSize = 14.sp)
                }
                Box(modifier=Modifier.size(64.dp).background(Color.White.copy(alpha=0.2f), RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Outlined.WbSunny, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(48.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                WeatherInfo(icon = Icons.Outlined.WaterDrop, label = "Rain", value = "12%")
                WeatherInfo(icon = Icons.Outlined.Opacity, label = "Humidity", value = "48%")
                WeatherInfo(icon = Icons.Outlined.Air, label = "Wind", value = "8mph")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("\"Looks like a good day for planting the north field.\"", color = Color.White.copy(alpha=0.9f), style = MaterialTheme.typography.bodySmall, fontStyle = FontStyle.Italic)

        }
    }
}

@Composable
fun WeatherInfo(icon: ImageVector, label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier=Modifier
        .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
        .padding(horizontal = 16.dp, vertical = 8.dp)) {
        Icon(icon, contentDescription = label, tint = Color.White)
        Spacer(modifier = Modifier.height(4.dp))
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(label, color = Color.White.copy(alpha=0.8f), fontSize = 12.sp)
    }
}

@Composable
fun WeeklyTips(tip: WeeklyTip) {
    Column(modifier=Modifier.padding(horizontal=16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Weekly Tips", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier=Modifier.weight(1f))
            Text("Verified", color=Color(0xFF38761D), fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        Spacer(modifier = Modifier.height(12.dp))
        TipCard(tip)
    }
}

@Composable
fun TipCard(tip: WeeklyTip) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier=Modifier.size(40.dp).background(Color(0xFFE8F5E9), CircleShape), contentAlignment = Alignment.Center) {
                    Icon(Icons.Outlined.Spa, contentDescription = null, tint = Color(0xFF38761D), modifier=Modifier.size(24.dp))
                }
                Spacer(modifier=Modifier.width(8.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(tip.title, fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(tip.description, fontSize = 12.sp, color = Color.Gray, lineHeight = 16.sp)
        }
    }
}


@Composable
fun FarmerAwareness() {
    Column(modifier=Modifier.padding(horizontal=16.dp)) {
        Text("Farmer Awareness", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.Black)
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier=Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            AwarenessCard(modifier=Modifier.weight(1f), title="Myth: Water Usage", duration="2:30")
            Spacer(modifier=Modifier.width(16.dp))
            AwarenessCard(modifier=Modifier.weight(1f), title="Intercropping Tips", duration="4:15")
        }
    }
}

@Composable
fun AwarenessCard(modifier: Modifier, title: String, duration: String) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF212121)),
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)) {
            Icon(Icons.Filled.PlayCircle, contentDescription = null, tint = Color(0xFF66BB6A), modifier = Modifier.size(48.dp))
        }
        Column(modifier=Modifier.padding(16.dp)) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(duration, color = Color.Gray, fontSize = 12.sp)
        }

    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    // DashboardScreen(authViewModel = AuthViewModel(), userName = "John Doe", userId = -1, currentRoute = "dashboard", onHome = {}, onAdvisory = {}, onNotifications = {}, onInsurance = {}, onSchemes = {}, onStories = {}, onSettings = {}, onPlanner = {}, onUpgrade = {}, onProfile = {})
}
