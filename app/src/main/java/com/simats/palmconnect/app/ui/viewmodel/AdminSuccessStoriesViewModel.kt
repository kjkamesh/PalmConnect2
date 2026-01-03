package com.simats.palmconnect.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simats.palmconnect.app.data.AuthRepository
import com.simats.palmconnect.app.data.model.SuccessStory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdminSuccessStoriesViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _pendingStories = MutableStateFlow<List<SuccessStory>>(emptyList())
    val pendingStories: StateFlow<List<SuccessStory>> = _pendingStories.asStateFlow()

    private val _approvedStories = MutableStateFlow<List<SuccessStory>>(emptyList())
    val approvedStories: StateFlow<List<SuccessStory>> = _approvedStories.asStateFlow()

    private val _featuredStories = MutableStateFlow<List<SuccessStory>>(emptyList())
    val featuredStories: StateFlow<List<SuccessStory>> = _featuredStories.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _actionCompleted = MutableStateFlow<String?>(null)
    val actionCompleted: StateFlow<String?> = _actionCompleted.asStateFlow()

    fun getStories(tab: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getAdminSuccessStories(tab)
                if (response.status == "success") {
                    when (tab) {
                        "pending" -> _pendingStories.value = response.data
                        "approved" -> _approvedStories.value = response.data
                        "featured" -> _featuredStories.value = response.data
                    }
                } else {
                    _error.value = response.message ?: "Failed to load stories."
                }
            } catch (e: Exception) {
                _error.value = "Failed to load stories: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun refreshAllTabs() {
        // We don't show a loading indicator for refreshes to make the UI smoother
        viewModelScope.launch {
            try {
                repository.getAdminSuccessStories("pending").takeIf { it.status == "success" }?.let { _pendingStories.value = it.data }
                repository.getAdminSuccessStories("approved").takeIf { it.status == "success" }?.let { _approvedStories.value = it.data }
                repository.getAdminSuccessStories("featured").takeIf { it.status == "success" }?.let { _featuredStories.value = it.data }
            } catch (e: Exception) {
                 _error.value = "Failed to refresh stories: ${e.message}"
            }
        }
    }

    fun approveStory(id: Int) {
        performAction {
            val response = repository.updateSuccessStoryStatus(id, "approved")
            if (response.status != "success") throw Exception(response.message)
            _actionCompleted.value = "Story approved successfully!"
        }
    }

    fun rejectStory(id: Int) {
        performAction {
            val response = repository.updateSuccessStoryStatus(id, "rejected")
            if (response.status != "success") throw Exception(response.message)
            _actionCompleted.value = "Story rejected successfully!"
        }
    }

    fun featureStory(id: Int, value: Int) {
        performAction {
            val response = repository.featureSuccessStory(id, value)
            if (response.status != "success") throw Exception(response.message)
            _actionCompleted.value = if (value == 1) "Story featured!" else "Story un-featured."
        }
    }

    private fun performAction(action: suspend () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            clearMessages()
            try {
                action()
                // On success, refresh all data
                refreshAllTabs()
            } catch (e: Exception) {
                _error.value = "Action failed: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearMessages() {
        _error.value = null
        _actionCompleted.value = null
    }
}
