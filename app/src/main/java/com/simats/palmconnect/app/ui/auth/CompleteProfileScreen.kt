package com.simats.palmconnect.app.ui.auth

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.simats.palmconnect.app.R
import com.simats.palmconnect.app.data.indianStates
import com.simats.palmconnect.app.ui.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompleteProfileScreen(
    authViewModel: AuthViewModel = viewModel(),
    userId: Int,
    email: String,
    onSaveSuccess: () -> Unit,
    onBack: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var state by remember { mutableStateOf(indianStates.keys.first()) }
    var district by remember { mutableStateOf(indianStates[state]?.first() ?: "") }
    var village by remember { mutableStateOf("") }
    var landSize by remember { mutableStateOf("0.0") }
    val soilTypeStr = stringResource(id = R.string.soil_red)
    var soilType by remember(soilTypeStr) { mutableStateOf(soilTypeStr) }
    val irrigationTypeStr = stringResource(id = R.string.irrigation_borewell)
    var irrigationType by remember(irrigationTypeStr) { mutableStateOf(irrigationTypeStr) }
    var plantingYear by remember { mutableStateOf("") }
    val context = LocalContext.current

    val profileUpdateState by authViewModel.profileUpdateState.collectAsState()

    profileUpdateState?.let {
        if (it.isSuccess) {
            Toast.makeText(context, "Profile updated successfully!", Toast.LENGTH_SHORT).show()
            onSaveSuccess()
        } else {
            Toast.makeText(context, it.exceptionOrNull()?.message ?: "Update failed", Toast.LENGTH_SHORT).show()
        }
    }

    val states = indianStates.keys.toList()
    val districts = indianStates[state] ?: emptyList()

    val soilTypes = listOf(
        stringResource(id = R.string.soil_alluvial),
        stringResource(id = R.string.soil_black),
        stringResource(id = R.string.soil_red),
        stringResource(id = R.string.soil_laterite),
        stringResource(id = R.string.soil_forest),
        stringResource(id = R.string.soil_arid)
    )
    val irrigationTypes = listOf(
        stringResource(id = R.string.irrigation_rainfed),
        stringResource(id = R.string.irrigation_canal),
        stringResource(id = R.string.irrigation_tank),
        stringResource(id = R.string.irrigation_open_well),
        stringResource(id = R.string.irrigation_borewell),
        stringResource(id = R.string.irrigation_drip)
    )

    LaunchedEffect(districts) {
        if (district !in districts) {
            district = districts.first()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F5F2))
            .padding(16.dp)
    ) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(id = R.string.back))
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(id = R.string.complete_profile_title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Help us tailor your experience",
                color = Color.Gray,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(32.dp))
            ProfileTextField(label = stringResource(id = R.string.email), value = email, onValueChange = {}, readOnly = true)
            ProfileTextField(label = stringResource(id = R.string.full_name), value = fullName, onValueChange = { fullName = it }, placeholder = stringResource(id = R.string.enter_your_name))
            Row(Modifier.fillMaxWidth()) {
                DropdownField(label = stringResource(id = R.string.state), options = states, selected = state, onSelected = { state = it }, modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.width(16.dp))
                DropdownField(label = stringResource(id = R.string.district), options = districts, selected = district, onSelected = { district = it }, modifier = Modifier.weight(1f))
            }
            ProfileTextField(label = stringResource(id = R.string.village), value = village, onValueChange = { village = it }, placeholder = stringResource(id = R.string.village_name))
            ProfileTextField(label = stringResource(id = R.string.land_size_hectares), value = landSize, onValueChange = { landSize = it }, keyboardType = KeyboardType.Number)
            DropdownField(label = stringResource(id = R.string.soil_type), options = soilTypes, selected = soilType, onSelected = { soilType = it })
            DropdownField(label = stringResource(id = R.string.irrigation_type), options = irrigationTypes, selected = irrigationType, onSelected = { irrigationType = it })
            ProfileTextField(label = stringResource(id = R.string.planting_year_optional), value = plantingYear, onValueChange = { plantingYear = it }, placeholder = stringResource(id = R.string.planting_year_yyyy), keyboardType = KeyboardType.Number)
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { authViewModel.updateProfile(userId, fullName, state, district, village, landSize, soilType, irrigationType) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38761D))
            ) {
                Text(stringResource(id = R.string.save_and_continue), fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun ProfileTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    readOnly: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            placeholder = { Text(placeholder) },
            modifier = Modifier.fillMaxWidth(),
            readOnly = readOnly,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF38761D),
                unfocusedBorderColor = Color.LightGray,
                focusedLabelColor = Color(0xFF38761D),
                unfocusedLabelColor = Color.Gray,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            shape = RoundedCornerShape(12.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(label: String, options: List<String>, selected: String, onSelected: (String) -> Unit, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = modifier.padding(vertical = 8.dp)) {
        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
            OutlinedTextField(
                value = selected,
                onValueChange = {}, // Not used
                readOnly = true,
                label = { Text(label) },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF38761D),
                    unfocusedBorderColor = Color.LightGray,
                    focusedLabelColor = Color(0xFF38761D),
                    unfocusedLabelColor = Color.Gray,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                ),
                shape = RoundedCornerShape(12.dp)
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                options.forEach { option ->
                    DropdownMenuItem(text = { Text(option) }, onClick = {
                        onSelected(option)
                        expanded = false
                    })
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun CompleteProfileScreenPreview() {
    CompleteProfileScreen(userId = 1, email = "farmer@gmail.com", onSaveSuccess = {}, onBack = {})
}
