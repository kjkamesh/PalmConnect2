package com.simats.palmconnect.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simats.palmconnect.app.data.AuthRepository
import com.simats.palmconnect.app.data.model.AdminDashboardData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AdminViewModel(private val repository: AuthRepository = AuthRepository()) : ViewModel() {

    private val _dashboardData = MutableStateFlow<AdminDashboardData?>(null)
    val dashboardData: StateFlow<AdminDashboardData?> = _dashboardData

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun getAdminDashboard() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getAdminDashboard()
                if (response.status == "success") {
                    _dashboardData.value = response.data
                }
            } catch (e: Exception) {
                _error.value = "Failed to load admin dashboard data: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
