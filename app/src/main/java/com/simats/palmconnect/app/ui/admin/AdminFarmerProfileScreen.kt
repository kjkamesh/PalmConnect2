package com.simats.palmconnect.app.ui.admin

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddComment
import androidx.compose.material.icons.filled.AssignmentInd
import androidx.compose.material.icons.filled.Flag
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
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminFarmerProfileScreen(
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Farmer Profile", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0C1F38),
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF0F2F5)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Profile Header
            ProfileHeader()
            // Admin Controls
            AdminControls()
            Spacer(modifier = Modifier.height(16.dp))
            // Detailed Cards
            InfoCard(title = "Land & Plantation Info", content = { LandInfo() })
            InfoCard(title = "AI Financial Summary", content = { FinancialSummary() })
            InfoCard(title = "Advisory History", content = { AdvisoryHistory() })
        }
    }
}

@Composable
fun ProfileHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(Color(0xFFEBEBEB)),
            contentAlignment = Alignment.Center
        ) {
            Text("RK", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text("Ravi Kumar", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("West Godavari, AP | Farmer ID: 12345", color = Color.Gray)
    }
}

@Composable
fun AdminControls() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(
            onClick = { /*TODO*/ },
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFEBEE), contentColor = Color.Red)
        ) {
            Icon(Icons.Default.Flag, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Mark High Priority")
        }
        Button(
            onClick = { /*TODO*/ },
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black)
        ) {
            Icon(Icons.Default.AssignmentInd, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Assign Officer")
        }
        Button(
            onClick = { /*TODO*/ },
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black)
        ) {
            Icon(Icons.Default.AddComment, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Add Note")
        }
    }
}

@Composable
fun InfoCard(title: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            content()
        }
    }
}

@Composable
fun LandInfo() {
    Row {
        InfoItem("Land Size", "5 Hectares", Modifier.weight(1f))
        InfoItem("Tree Age", "3 Years", Modifier.weight(1f))
        InfoItem("Soil Type", "Red Soil", Modifier.weight(1f))
    }
}

@Composable
fun FinancialSummary() {
    Column {
        Row {
            InfoItem("Predicted Income", "₹2,45,000/yr", Modifier.weight(1f))
            InfoItem("Risk Level", "Low", Modifier.weight(1f), valueColor = Color(0xFF388E3C))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Year-wise Income Plan (Next 5 Years)", fontWeight = FontWeight.Bold)
        Text("Year 4-5: ₹85,000 (Early Bearing)")
        Text("Year 6-8: ₹2,45,000 (Peak Income)")
    }
}

@Composable
fun AdvisoryHistory() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Sent: 'Apply for NMEO-OP subsidy' on 15 Oct 2023")
        Text("Sent: 'Enroll in crop insurance' on 01 Oct 2023")
    }
}

@Composable
fun InfoItem(label: String, value: String, modifier: Modifier = Modifier, valueColor: Color = Color.Unspecified) {
    Column(modifier = modifier) {
        Text(label, color = Color.Gray, fontSize = 14.sp)
        Text(value, fontWeight = FontWeight.Bold, color = valueColor, fontSize = 16.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun AdminFarmerProfileScreenPreview() {
    AdminFarmerProfileScreen(onBack = {})
}

