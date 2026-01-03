package com.simats.palmconnect.app.ui.advisory

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.simats.palmconnect.app.R
import com.simats.palmconnect.app.data.model.Notification
import com.simats.palmconnect.app.ui.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    authViewModel: AuthViewModel = viewModel(),
    onBack: () -> Unit
) {
    val notifications by authViewModel.notifications.collectAsState()
    val loginResponse by authViewModel.loginResponse.collectAsState()

    LaunchedEffect(loginResponse) {
        loginResponse?.let {
            authViewModel.getNotifications(it.userId)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notifications") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF9F5F2),
                    titleContentColor = Color.Black,
                    navigationIconContentColor = Color.Black
                )
            )
        },
        containerColor = Color(0xFFF9F5F2)
    ) { padding ->
        if (notifications.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No notifications yet.")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
            ) {
                items(notifications) { notification ->
                    NotificationCard(notification)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

private data class NotificationDisplayInfo(
    val icon: Int,
    val iconColor: Color
)

private fun getNotificationDisplayInfo(notification: Notification): NotificationDisplayInfo {
    return when {
        notification.title.contains("Subsidy", ignoreCase = true) -> {
            NotificationDisplayInfo(R.drawable.ic_check_circle, Color(0xFF4CAF50))
        }
        notification.title.contains("Alert", ignoreCase = true) -> {
            NotificationDisplayInfo(R.drawable.ic_warning, Color(0xFFFFA000))
        }
        notification.title.contains("Story", ignoreCase = true) -> {
            NotificationDisplayInfo(R.drawable.ic_stories, Color(0xFF2196F3))
        }
        notification.title.contains("Document", ignoreCase = true) -> {
            NotificationDisplayInfo(R.drawable.ic_document, Color(0xFFF44336))
        }
        else -> {
            NotificationDisplayInfo(R.drawable.ic_notifications_active, Color.Gray)
        }
    }
}

@Composable
fun NotificationCard(notification: Notification) {
    val displayInfo = getNotificationDisplayInfo(notification)
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(displayInfo.iconColor.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = displayInfo.icon),
                    contentDescription = null,
                    tint = displayInfo.iconColor
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = notification.title, fontWeight = FontWeight.Bold)
                Text(text = notification.message, color = Color.Gray, fontSize = 14.sp)
            }
            Text(text = notification.timestamp, color = Color.Gray, fontSize = 12.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NotificationsScreenPreview() {
    NotificationsScreen(onBack = {})
}
