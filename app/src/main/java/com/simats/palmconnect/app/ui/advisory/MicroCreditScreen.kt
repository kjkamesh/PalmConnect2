package com.simats.palmconnect.app.ui.advisory

import android.content.Intent
import android.net.Uri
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
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.simats.palmconnect.app.data.model.CreditProvider
import com.simats.palmconnect.app.data.repository.CreditRepository
import com.simats.palmconnect.app.data.repository.InsuranceRepository
import com.simats.palmconnect.app.di.RetrofitClient
import com.simats.palmconnect.app.di.ViewModelFactory
import com.simats.palmconnect.app.ui.viewmodel.CreditViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MicroCreditScreen(
    onBack: () -> Unit,
    creditViewModel: CreditViewModel = viewModel(
        factory = ViewModelFactory(
            InsuranceRepository(RetrofitClient.instance),
            CreditRepository(RetrofitClient.instance)
        )
    )
) {
    val creditProviders by creditViewModel.creditProviders.collectAsState()
    val isLoading by creditViewModel.isLoading.collectAsState()
    val error by creditViewModel.error.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        creditViewModel.getCreditProviders()
    }

    LaunchedEffect(error) {
        error?.let {
            snackbarHostState.showSnackbar(it)
            creditViewModel.clearError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Micro-Credit") },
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
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color(0xFFF9F5F2)
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            item {
                PartnerInstitutionsCard()
                Spacer(modifier = Modifier.height(16.dp))
            }

            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillParentMaxSize()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            } else if (creditProviders.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillParentMaxSize()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No credit providers available at the moment.")
                    }
                }
            } else {
                items(creditProviders) { provider ->
                    LoanProviderCard(
                        bankName = provider.bank_name,
                        interestRate = "${provider.interest_rate}% p.a.",
                        loanType = provider.loan_type,
                        eligibility = provider.eligibility,
                        url = provider.apply_url
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun PartnerInstitutionsCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Partner Institutions", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text(
                text = "We have partnered with leading banks to provide low-interest loans specifically for oil palm farmers.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun LoanProviderCard(bankName: String, interestRate: String, loanType: String, eligibility: String, url: String) {
    val context = LocalContext.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(bankName, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                OutlinedButton(
                    onClick = { /*TODO*/ },
                    shape = RoundedCornerShape(20.dp),
                ) {
                    Text(loanType, color = Color.Gray)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(interestRate, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32), fontSize = 24.sp)
                Spacer(modifier = Modifier.padding(start = 10.dp))
                Text("Interest Rate", color = Color.Gray, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("ELIGIBILITY", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
            Text(eligibility, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedButton(
                onClick = { 
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    context.startActivity(intent)
                 },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors()
            ) {
                Text("Apply on Website")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MicroCreditScreenPreview() {
    MicroCreditScreen(onBack = { })
}
