package com.simats.palmconnect.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simats.palmconnect.app.data.model.CreditProvider
import com.simats.palmconnect.app.data.repository.CreditRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CreditViewModel(private val repository: CreditRepository) : ViewModel() {

    private val _creditProviders = MutableStateFlow<List<CreditProvider>>(emptyList())
    val creditProviders: StateFlow<List<CreditProvider>> = _creditProviders

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun getCreditProviders() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _creditProviders.value = repository.getCreditProviders()
            } catch (e: Exception) {
                _error.value = e.message
            }
            _isLoading.value = false
        }
    }

    fun clearError() {
        _error.value = null
    }
}
