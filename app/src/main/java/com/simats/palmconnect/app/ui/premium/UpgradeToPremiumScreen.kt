package com.simats.palmconnect.app.ui.premium

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.palmconnect.app.data.model.PremiumPlan
import com.simats.palmconnect.app.ui.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpgradeToPremiumScreen(
    authViewModel: AuthViewModel,
    onBack: () -> Unit,
    onPlanSelected: (planId: Int, planName: String, planPrice: String) -> Unit
) {
    val premiumPlans by authViewModel.premiumPlans.collectAsState()
    val isLoading by authViewModel.isLoading.collectAsState()
    var selectedPlanId by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(Unit) {
        authViewModel.getPremiumPlans()
    }

    // Default to selecting the yearly plan if available
    LaunchedEffect(premiumPlans) {
        premiumPlans.find { it.durationDays > 30 }?.id?.let {
            selectedPlanId = it
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Upgrade to Premium") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        containerColor = Color(0xFFF9F5F2)
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        item {
                            Icon(
                                imageVector = Icons.Default.WorkspacePremium,
                                contentDescription = "Premium",
                                tint = Color(0xFFF1C40F),
                                modifier = Modifier.size(64.dp)
                            )
                        }
                        item { Spacer(modifier = Modifier.height(16.dp)) }
                        item {
                            Text("Maximize Your Yield", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        }
                        item {
                            Text(
                                "Get personalized expert advice and advanced tools.",
                                color = Color.Gray,
                                textAlign = TextAlign.Center
                            )
                        }
                        item { Spacer(modifier = Modifier.height(32.dp)) }

                        items(premiumPlans) { plan ->
                            val isSelected = selectedPlanId == plan.id
                            PlanCard(plan = plan, isSelected = isSelected, onPlanClicked = { selectedPlanId = plan.id })
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                    Button(
                        onClick = {
                            premiumPlans.find { it.id == selectedPlanId }?.let {
                                onPlanSelected(it.id, it.name, it.price)
                            }
                        },
                        enabled = selectedPlanId != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text("Continue")
                    }
                }
            }
        }
    }
}

@Composable
fun PlanCard(plan: PremiumPlan, isSelected: Boolean, onPlanClicked: () -> Unit) {
    val isYearly = plan.durationDays > 30
    val borderColor = if (isSelected) Color(0xFF38761D) else Color.LightGray
    val backgroundColor = if (isSelected) Color(0xFFE8F5E9) else Color.White

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onPlanClicked),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            if (isYearly) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "BEST VALUE",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .background(Color(0xFF38761D), RoundedCornerShape(4.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                    Row(modifier = Modifier.align(Alignment.CenterEnd)) {
                        Text("₹${plan.price}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    }
                }
                Text(plan.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("Billed annually", color = Color.Gray)
                Spacer(modifier = Modifier.height(16.dp))
                PremiumFeature("Personalized Fertilizer Schedule")
                PremiumFeature("Priority Expert Access")
                PremiumFeature("Advanced Weather Alerts")
                PremiumFeature("Market Price Trends")
            } else {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(plan.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    Text("₹${plan.price}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text(" /mo", color = Color.Gray)
                }
                Text("Flexible billing", color = Color.Gray)
            }
        }
    }
}

@Composable
fun PremiumFeature(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFFF1C40F))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text)
    }
}

@Preview(showBackground = true)
@Composable
fun UpgradeToPremiumScreenPreview() {
    // This preview will not show dynamic data
    // UpgradeToPremiumScreen(authViewModel = AuthViewModel(), onBack = {}, onPlanSelected = { _, _, _ -> })
}
