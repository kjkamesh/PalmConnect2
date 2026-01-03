package com.simats.palmconnect.app.ui.auth

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.palmconnect.app.MainActivity
import com.simats.palmconnect.app.R

data class Language(val name: String, val nativeName: String, val code: String)

@Composable
fun LanguageSelectionScreen(
    onContinue: () -> Unit
) {
    val languages = listOf(
        Language(stringResource(R.string.language_english), stringResource(R.string.language_english_native), "en"),
        Language(stringResource(R.string.language_telugu), stringResource(R.string.language_telugu_native), "te"),
        Language(stringResource(R.string.language_hindi), stringResource(R.string.language_hindi_native), "hi"),
        Language(stringResource(R.string.language_tamil), stringResource(R.string.language_tamil_native), "ta"),
        Language(stringResource(R.string.language_malayalam), stringResource(R.string.language_malayalam_native), "ml"),
        Language(stringResource(R.string.language_marathi), stringResource(R.string.language_marathi_native), "mr"),
        Language(stringResource(R.string.language_kannada), stringResource(R.string.language_kannada_native), "kn")
    )
    var selectedLanguage by remember { mutableStateOf(languages.first()) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F5F2))
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(id = R.string.select_language),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(id = R.string.choose_preferred_language),
            color = Color.Gray,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(languages) { language ->
                LanguageItem(language, selectedLanguage == language) {
                    selectedLanguage = language
                }
            }
        }
        Button(
            onClick = { 
                val sharedPref = context.getSharedPreferences("PalmConnect_Preferences", Context.MODE_PRIVATE)
                val currentCode = sharedPref.getString("language_code", "en")

                if (currentCode != selectedLanguage.code) {
                    with(sharedPref.edit()) {
                        putString("language_code", selectedLanguage.code)
                        commit()
                    }
                    val intent = Intent(context, MainActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                    context.startActivity(intent)
                } else {
                    onContinue()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38761D))
        ) {
            Text(stringResource(id = R.string.continue_button), fontSize = 18.sp)
        }
    }
}

@Composable
fun LanguageItem(language: Language, isSelected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .border(
                width = 1.dp,
                color = if (isSelected) Color(0xFF38761D) else Color.LightGray,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = language.name, fontWeight = FontWeight.Bold)
            Text(text = language.nativeName, color = Color.Gray)
        }
        if (isSelected) {
            Spacer(modifier = Modifier.weight(1f))
            Box(
                modifier = Modifier
                    .background(Color(0xFF38761D), shape = RoundedCornerShape(50))
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.padding(4.dp)
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun LanguageSelectionScreenPreview() {
    LanguageSelectionScreen(onContinue = {})
}
