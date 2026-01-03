package com.simats.palmconnect.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simats.palmconnect.app.data.model.InsurancePlan
import com.simats.palmconnect.app.data.repository.InsuranceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class InsuranceViewModel(private val repository: InsuranceRepository) : ViewModel() {

    private val _insurancePlans = MutableStateFlow<List<InsurancePlan>>(emptyList())
    val insurancePlans: StateFlow<List<InsurancePlan>> = _insurancePlans

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun getInsurancePlans(lang: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _insurancePlans.value = repository.getInsurancePlans(lang)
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
