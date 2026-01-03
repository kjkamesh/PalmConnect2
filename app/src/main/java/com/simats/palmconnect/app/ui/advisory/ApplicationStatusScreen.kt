package com.simats.palmconnect.app.ui.advisory

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.simats.palmconnect.app.data.model.SchemeApplication
import com.simats.palmconnect.app.ui.viewmodel.AuthViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplicationStatusScreen(
    authViewModel: AuthViewModel = viewModel(),
    onBack: () -> Unit) {
    val myApplications by authViewModel.myApplications.collectAsState()
    val loginResponse by authViewModel.loginResponse.collectAsState()

    LaunchedEffect(loginResponse) {
        loginResponse?.let {
            authViewModel.getMyApplications(it.userId)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Application Status") },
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
        if (myApplications.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                if (loginResponse == null) {
                    CircularProgressIndicator()
                } else {
                    Text("You haven't applied for any schemes yet.")
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
            ) {
                items(myApplications) { application ->
                    ApplicationStatusCard(application)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun ApplicationStatusCard(application: SchemeApplication) {
    val isDisbursed = application.status.equals("disbursed", ignoreCase = true)
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isDisbursed) Color(0xFFE8F5E9) else Color.White
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(application.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                Text(application.status, color = if(isDisbursed) Color(0xFF38761D) else Color(0xFFF1C40F), fontWeight = FontWeight.Bold)
            }
            Text("Applied on ${application.appliedAt}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Spacer(modifier = Modifier.height(16.dp))
            if (isDisbursed) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = Color(0xFF38761D), modifier = Modifier.size(36.dp))
                    Column(modifier = Modifier.padding(start=10.dp)) {
                        application.remarks?.let {
                            Text(it, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }
            } else {
                StatusStep(label = "Application Submitted", date = application.appliedAt, isCompleted = true)
                StatusStep(label = "Document Verification", date = "In Progress", isCompleted = application.status.equals("Under Review", ignoreCase = true))
                StatusStep(label = "Field Inspection", date = "Pending", isCompleted = false)
                StatusStep(label = "Amount Disbursement", date = "Pending", isCompleted = false)
            }
        }
    }
}

@Composable
fun StatusStep(label: String, date: String, isCompleted: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = null,
            tint = if (isCompleted) Color(0xFF38761D) else Color.Gray,
            modifier = Modifier.size(24.dp)
        )
        Column(modifier = Modifier.padding(start = 10.dp)) {
            Text(label, fontWeight = if (isCompleted) FontWeight.Bold else FontWeight.Normal)
            Text(date, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
}

@Preview(showBackground = true)
@Composable
fun ApplicationStatusScreenPreview() {
    ApplicationStatusScreen(onBack = { })
}
