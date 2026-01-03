package com.simats.palmconnect.app.ui.advisory

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.simats.palmconnect.app.R
import com.simats.palmconnect.app.data.model.Scheme
import com.simats.palmconnect.app.ui.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GovernmentSchemesScreen(
    authViewModel: AuthViewModel = viewModel(),
    onBack: () -> Unit,
    onTrackApplication: () -> Unit
) {
    var selectedChip by remember { mutableStateOf("All Schemes") }
    val schemes by authViewModel.schemes.collectAsState()
    val state by authViewModel.state.collectAsState()
    val loginResponse by authViewModel.loginResponse.collectAsState()
    val isLoading by authViewModel.isLoading.collectAsState()
    val error by authViewModel.error.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val lang = "en" // TODO: Get from user preferences

    LaunchedEffect(loginResponse) {
        loginResponse?.let {
            if (state == null) {
                authViewModel.getProfile(it.userId)
            }
        }
    }

    LaunchedEffect(state) {
        state?.let {
            authViewModel.getSchemes(it, lang)
        }
    }

    LaunchedEffect(error) {
        error?.let {
            snackbarHostState.showSnackbar(it)
            authViewModel.clearError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Government Schemes") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /*TODO*/ }) {
                        Icon(painterResource(id = R.drawable.ic_notification), contentDescription = "Notifications")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF9F5F2),
                    titleContentColor = Color.Black,
                    navigationIconContentColor = Color.Black,
                    actionIconContentColor = Color.Black
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color(0xFFF9F5F2)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SchemeChoiceChip("All Schemes", selectedChip == "All Schemes") { selectedChip = it }
                SchemeChoiceChip("Central", selectedChip == "Central") { selectedChip = it }
                SchemeChoiceChip("State", selectedChip == "State") { selectedChip = it }
            }
            Spacer(modifier = Modifier.height(16.dp))
            if (isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (schemes.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No schemes found for your state.")
                }
            } else {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    val filteredSchemes = when (selectedChip) {
                        "Central" -> schemes.filter { it.govtType == "Central" }
                        "State" -> schemes.filter { it.govtType == "State" }
                        else -> schemes
                    }
                    items(filteredSchemes) { scheme ->
                        SchemeCard(
                            scheme = scheme,
                            onApplyClick = {
                                // TODO: Navigate to apply screen
                            }
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            TrackApplicationCard(onClick = onTrackApplication)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchemeChoiceChip(label: String, selected: Boolean, onChipClick: (String) -> Unit) {
    FilterChip(
        label = { Text(label) },
        selected = selected,
        onClick = { onChipClick(label) },
        shape = RoundedCornerShape(16.dp)
    )
}

@Composable
fun SchemeCard(scheme: Scheme, onApplyClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onApplyClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(scheme.govtType, color = Color.Gray, fontWeight = FontWeight.Bold)
                Text(scheme.benefitLabel, color = Color(0xFF38761D), fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(scheme.titleEn, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
            Text(scheme.descriptionEn, color = Color.Gray, style = MaterialTheme.typography.bodyMedium)
            Text("View Details", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun TrackApplicationCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(painter = painterResource(id = R.drawable.ic_credit_card), contentDescription = null, tint = Color.Blue)
            Spacer(modifier = Modifier.padding(start = 10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Track Applications", fontWeight = FontWeight.Bold)
                Text("Check status of applied schemes", color = Color.Gray)
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GovernmentSchemesScreenPreview() {
    GovernmentSchemesScreen(onBack = {}, onTrackApplication = {})
}
