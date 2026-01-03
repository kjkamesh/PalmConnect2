package com.simats.palmconnect.app.ui.planner

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.palmconnect.app.data.model.PlannerRequest
import com.simats.palmconnect.app.ui.viewmodel.PlannerViewModel
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlannerInputScreen(
    plannerViewModel: PlannerViewModel,
    onBack: () -> Unit,
    onPlanGenerated: () -> Unit
) {
    val isLoading by plannerViewModel.isLoading.collectAsState()
    val error by plannerViewModel.error.collectAsState()
    val context = LocalContext.current

    var landSize by remember { mutableStateOf("") }
    var treeAge by remember { mutableStateOf("") }
    var treeCount by remember { mutableStateOf("") }
    var soilType by remember { mutableStateOf("Red Soil") }
    var irrigationType by remember { mutableStateOf("Drip Irrigation") }
    var farmerCategory by remember { mutableStateOf("Marginal") }
    var loanAmount by remember { mutableStateOf("0") }
    var insurance by remember { mutableStateOf(false) }
    var subsidy by remember { mutableStateOf("0") }
    var misconceptionScore by remember { mutableFloatStateOf(0.3f) }
    var trustIndex by remember { mutableFloatStateOf(0.7f) }

    val isFormValid by remember(landSize, treeAge, treeCount) {
        mutableStateOf(
            (landSize.toFloatOrNull() ?: 0f) > 0f &&
            (treeAge.toIntOrNull() ?: 0) > 0 &&
            (treeCount.toIntOrNull() ?: 0) > 0
        )
    }

    LaunchedEffect(plannerViewModel) {
        plannerViewModel.navigateToResults.collectLatest {
            onPlanGenerated()
        }
    }

    LaunchedEffect(error) {
        error?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
            plannerViewModel.clearError()
        }
    }

    Scaffold(
        containerColor = Color(0xFFF0F3F6)
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Header() }
            item {
                FarmerDetailsCard(
                    landSize = landSize,
                    onLandSizeChange = { landSize = it },
                    treeAge = treeAge,
                    onTreeAgeChange = { treeAge = it },
                    treeCount = treeCount,
                    onTreeCountChange = { treeCount = it },
                    soilType = soilType,
                    onSoilTypeChange = { soilType = it },
                    irrigationType = irrigationType,
                    onIrrigationTypeChange = { irrigationType = it },
                    farmerCategory = farmerCategory,
                    onFarmerCategoryChange = { farmerCategory = it },
                    loanAmount = loanAmount,
                    onLoanAmountChange = { loanAmount = it },
                    insurance = insurance,
                    onInsuranceChange = { insurance = it },
                    subsidy = subsidy,
                    onSubsidyChange = { subsidy = it },
                    misconceptionScore = misconceptionScore,
                    onMisconceptionScoreChange = { misconceptionScore = it },
                    trustIndex = trustIndex,
                    onTrustIndexChange = { trustIndex = it }
                )
            }
            item {
                if (isLoading) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                } else {
                    CalculateButton(enabled = isFormValid) {
                        val request = PlannerRequest(
                            landSize = landSize.toFloat(),
                            treeAge = treeAge.toInt(),
                            treeCount = treeCount.toInt(),
                            soilType = soilType,
                            irrigationType = irrigationType,
                            farmerCategory = farmerCategory,
                            loanAmount = loanAmount.toIntOrNull() ?: 0,
                            insurance = if (insurance) 1 else 0,
                            subsidy = subsidy.toIntOrNull() ?: 0,
                            misconceptionScore = misconceptionScore,
                            trustIndex = (trustIndex * 100).toInt()
                        )
                        plannerViewModel.getPlan(request)
                    }
                }
            }
        }
    }
}

@Composable
fun Header() {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF006400)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("PalmConnect", color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("NMEO-OP", color = Color.White, style = MaterialTheme.typography.labelSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text("AI-based Financial Planning for Oil Palm Farmers", color = Color.White, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun FarmerDetailsCard(
    landSize: String,
    onLandSizeChange: (String) -> Unit,
    treeAge: String,
    onTreeAgeChange: (String) -> Unit,
    treeCount: String,
    onTreeCountChange: (String) -> Unit,
    soilType: String,
    onSoilTypeChange: (String) -> Unit,
    irrigationType: String,
    onIrrigationTypeChange: (String) -> Unit,
    farmerCategory: String,
    onFarmerCategoryChange: (String) -> Unit,
    loanAmount: String,
    onLoanAmountChange: (String) -> Unit,
    insurance: Boolean,
    onInsuranceChange: (Boolean) -> Unit,
    subsidy: String,
    onSubsidyChange: (String) -> Unit,
    misconceptionScore: Float,
    onMisconceptionScoreChange: (Float) -> Unit,
    trustIndex: Float,
    onTrustIndexChange: (Float) -> Unit
) {
    var expanded by remember { mutableStateOf(true) }

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Farmer Details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Icon(Icons.Default.ArrowDropDown, contentDescription = if (expanded) "Collapse" else "Expand")
            }
            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("Land Information", fontWeight = FontWeight.SemiBold)
                    OutlinedTextField(value = landSize, onValueChange = onLandSizeChange, label = { Text("Land Size (Acres)") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                    OutlinedTextField(value = treeAge, onValueChange = onTreeAgeChange, label = { Text("Tree Age (Years)") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                    OutlinedTextField(value = treeCount, onValueChange = onTreeCountChange, label = { Text("Tree Count") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                    DropdownInput(label = "Soil Type", items = listOf("Red Soil", "Alluvial Soil", "Black Soil", "Laterite Soil"), selectedItem = soilType, onItemSelected = onSoilTypeChange)
                    DropdownInput(label = "Irrigation Type", items = listOf("Drip Irrigation", "Canal Irrigation", "Rainfed", "Borewell"), selectedItem = irrigationType, onItemSelected = onIrrigationTypeChange)

                    Text("Financial Details", fontWeight = FontWeight.SemiBold)
                    SegmentedControl(selected = farmerCategory, onSelected = onFarmerCategoryChange)
                    OutlinedTextField(value = loanAmount, onValueChange = onLoanAmountChange, label = { Text("Loan Amount") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Insurance Taken", modifier = Modifier.weight(1f))
                        Switch(checked = insurance, onCheckedChange = onInsuranceChange)
                    }
                    OutlinedTextField(value = subsidy, onValueChange = onSubsidyChange, label = { Text("Subsidy Amount") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))

                    Text("Community & Trust", fontWeight = FontWeight.SemiBold)
                    LabeledSlider(value = trustIndex, onValueChange = onTrustIndexChange, label = "Community Trust Index", range = 0f..1f, steps = 9)
                    LabeledSlider(value = misconceptionScore, onValueChange = onMisconceptionScoreChange, label = "Misconception Score", range = 0f..1f, steps = 9)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun SegmentedControl(selected: String, onSelected: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color.LightGray.copy(alpha = 0.5f))
            .padding(2.dp)
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(6.dp))
                .background(if (selected == "Marginal") Color(0xFF006400) else Color.Transparent)
                .clickable { onSelected("Marginal") }
                .padding(vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Marginal", color = if (selected == "Marginal") Color.White else Color.Black)
        }
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(6.dp))
                .background(if (selected == "Small") Color(0xFF006400) else Color.Transparent)
                .clickable { onSelected("Small") }
                .padding(vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Small", color = if (selected == "Small") Color.White else Color.Black)
        }
    }
}

@Composable
fun LabeledSlider(value: Float, onValueChange: (Float) -> Unit, label: String, range: ClosedFloatingPointRange<Float>, steps: Int) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Text("${(value * 10).toInt()}/10", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
        }
        Slider(value = value, onValueChange = onValueChange, valueRange = range, steps = steps)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownInput(label: String, items: List<String>, selectedItem: String, onItemSelected: (String) -> Unit) {
    var isExpanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(expanded = isExpanded, onExpandedChange = { isExpanded = it }) {
        OutlinedTextField(
            value = selectedItem,
            onValueChange = {},
            label = { Text(label) },
            readOnly = true,
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
            modifier = Modifier.fillMaxWidth().menuAnchor()
        )
        ExposedDropdownMenu(expanded = isExpanded, onDismissRequest = { isExpanded = false }) {
            items.forEach { item ->
                DropdownMenuItem(text = { Text(item) }, onClick = {
                    onItemSelected(item)
                    isExpanded = false
                })
            }
        }
    }
}

@Composable
fun CalculateButton(enabled: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(if (enabled) Color(0xFF006400) else Color.Gray)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.Calculate, contentDescription = null, tint = Color.White)
            Text("Calculate Financial Plan", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

private fun Float.format(digits: Int) = "%.${digits}f".format(this)
