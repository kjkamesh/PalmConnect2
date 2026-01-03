package com.simats.palmconnect.app.ui.settings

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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.simats.palmconnect.app.R
import com.simats.palmconnect.app.ui.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyProfileScreen(
    authViewModel: AuthViewModel = viewModel(),
    onBack: () -> Unit,
    onEditProfile: () -> Unit,
    onDocuments: () -> Unit,
    onNotifications: () -> Unit
) {
    val loginResponse by authViewModel.loginResponse.collectAsState()
    val userName by authViewModel.userName.collectAsState()
    val email by authViewModel.email.collectAsState()

    LaunchedEffect(loginResponse) {
        loginResponse?.let {
            authViewModel.getProfile(it.userId)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onNotifications) {
                        Icon(painterResource(id = R.drawable.ic_notifications_active), contentDescription = "Notifications")
                    }
                }
            )
        },
        containerColor = Color(0xFFF9F5F2)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileHeader(userName = userName ?: "", email = email ?: "")
            Spacer(modifier = Modifier.height(16.dp))
            ActionButtons(onEditProfile = onEditProfile, onDocuments = onDocuments)
            Spacer(modifier = Modifier.height(32.dp))
            FarmDetails(authViewModel = authViewModel)
        }
    }
}

@Composable
fun ProfileHeader(userName: String, email: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(Color(0xFFEBEBEB)),
            contentAlignment = Alignment.Center
        ) {
            Text(userName.take(2).uppercase(), fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(userName, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
        Text(email, color = Color.Gray)
    }
}

@Composable
fun ActionButtons(onEditProfile: () -> Unit, onDocuments: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        ActionButton(icon = Icons.Default.Edit, text = "Edit Profile", onClick = onEditProfile)
        ActionButton(icon = painterResource(id = R.drawable.ic_document), text = "Documents", onClick = onDocuments)
    }
}

@Composable
fun ActionButton(icon: Any, text: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        onClick = onClick
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            if (icon is Int) {
                Icon(painterResource(id = icon), contentDescription = text)
            } else if (icon is ImageVector) {
                Icon(imageVector = icon, contentDescription = text)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(text)
        }
    }
}

@Composable
fun FarmDetails(authViewModel: AuthViewModel) {
    val state by authViewModel.state.collectAsState()
    val district by authViewModel.district.collectAsState()
    val village by authViewModel.village.collectAsState()
    val landSize by authViewModel.landSize.collectAsState()
    val soilType by authViewModel.soilType.collectAsState()
    val irrigationType by authViewModel.irrigationType.collectAsState()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Farm Details", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            FarmDetailItem(icon = Icons.Default.LocationOn, text = "${district ?: ""}, ${state ?: ""}", subtext = village ?: "")
            Spacer(modifier = Modifier.height(16.dp))
            FarmDetailItem(icon = R.drawable.ic_advisory, text = "${landSize ?: ""} • ${soilType ?: ""}", subtext = irrigationType ?: "")
        }
    }
}

@Composable
fun FarmDetailItem(icon: Any, text: String, subtext: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        if (icon is Int) {
            Icon(painterResource(id = icon), contentDescription = null, tint = Color.Gray)
        } else if (icon is ImageVector) {
            Icon(imageVector = icon, contentDescription = null, tint = Color.Gray)
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text)
            Text(subtext, color = Color.Gray, fontSize = 12.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyProfileScreenPreview() {
    MyProfileScreen(onBack = { }, onEditProfile = { }, onDocuments = { }, onNotifications = { })
}
