package com.simats.palmconnect.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simats.palmconnect.app.data.AuthRepository
import com.simats.palmconnect.app.data.model.Advisory
import com.simats.palmconnect.app.data.model.Expert
import com.simats.palmconnect.app.data.model.SavedAdvisory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// This is the single, correct ViewModel for all advisory-related screens.
class AdvisoryViewModel(private val repository: AuthRepository = AuthRepository()) : ViewModel() {

    // For AdvisoryScreen
    private val _publishedAdvisories = MutableStateFlow<List<Advisory>>(emptyList())
    val publishedAdvisories: StateFlow<List<Advisory>> = _publishedAdvisories.asStateFlow()

    // For LocalExpertsScreen
    private val _experts = MutableStateFlow<List<Expert>>(emptyList())
    val experts: StateFlow<List<Expert>> = _experts.asStateFlow()

    // For SavedAdvisoriesScreen
    private val _savedAdvisories = MutableStateFlow<List<SavedAdvisory>>(emptyList())
    val savedAdvisories: StateFlow<List<SavedAdvisory>> = _savedAdvisories.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun loadPublishedAdvisories() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getPublishedAdvisories()
                if (response.status == "success") {
                    _publishedAdvisories.value = response.data
                } else {
                    _error.value = response.message ?: "Failed to load advisories."
                }
            } catch (e: Exception) {
                _error.value = "Failed to load advisories: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getLocalExperts(state: String, district: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getLocalExperts(state, district)
                if (response.status == "success") {
                    _experts.value = response.experts
                } else {
                    _error.value = "Failed to load experts."
                }
            } catch (e: Exception) {
                _error.value = "Failed to load experts: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getSavedAdvisories(userId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getSavedAdvisories(userId)
                if (response.status == "success") {
                    _savedAdvisories.value = response.data
                } else {
                    _error.value = "Failed to load saved advisories."
                }
            } catch (e: Exception) {
                _error.value = "Failed to load saved advisories: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}
