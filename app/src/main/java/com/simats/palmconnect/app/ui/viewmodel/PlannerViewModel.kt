package com.simats.palmconnect.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simats.palmconnect.app.data.PlannerRepository
import com.simats.palmconnect.app.data.model.AiResult
import com.simats.palmconnect.app.data.model.PlannerRequest
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PlannerViewModel(private val repository: PlannerRepository = PlannerRepository()) : ViewModel() {

    private val _plannerState = MutableStateFlow<Result<AiResult>?>(null)
    val plannerState: StateFlow<Result<AiResult>?> = _plannerState

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _navigateToResults = MutableSharedFlow<Unit>()
    val navigateToResults: SharedFlow<Unit> = _navigateToResults

    fun getPlan(request: PlannerRequest) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val response = repository.getPlan(request)
                if (response.status == "success" && response.aiResult != null) {
                    _plannerState.value = Result.success(response.aiResult)
                    _navigateToResults.emit(Unit) // Emit navigation event on success
                } else {
                    throw Exception("AI service returned an error.")
                }
            } catch (e: Exception) {
                _plannerState.value = Result.failure(e)
                _error.value = "Failed to get plan: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}
