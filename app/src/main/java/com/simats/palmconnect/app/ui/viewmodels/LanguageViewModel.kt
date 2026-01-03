package com.simats.palmconnect.app.ui.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import java.util.Locale

class LanguageViewModel : ViewModel() {
    val locale = mutableStateOf(Locale.getDefault())

    fun onLanguageSelected(language: String) {
        locale.value = Locale(language)
    }
}