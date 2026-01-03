package com.simats.palmconnect.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simats.palmconnect.app.data.AuthRepository
import com.simats.palmconnect.app.data.model.Advisory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

class AdminAdvisoryViewModel(private val repository: AuthRepository = AuthRepository()) : ViewModel() {

    private val _advisories = MutableStateFlow<List<Advisory>>(emptyList())
    val advisories: StateFlow<List<Advisory>> = _advisories.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _actionCompleted = MutableStateFlow<String?>(null)
    val actionCompleted: StateFlow<String?> = _actionCompleted.asStateFlow()

    init {
        loadAllAdvisories()
    }

    fun loadAllAdvisories() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getAllAdvisories()
                if (response.status == "success") {
                    _advisories.value = response.data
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

    fun createAdvisory(title: String, content: String, image: File?) {
        performAction("Creating advisory...") {
            val response = repository.createAdvisory(title, content, image)
            if (response.status != "success") throw Exception(response.message)
            _actionCompleted.value = "Advisory created successfully!"
        }
    }

    fun deleteAdvisory(id: Int) {
        performAction("Deleting advisory...") {
            val response = repository.deleteAdvisory(id)
            if (response.status != "success") throw Exception(response.message)
            _actionCompleted.value = "Advisory deleted successfully!"
        }
    }

    fun publishAdvisory(id: Int, publish: Boolean) {
        val status = if (publish) "published" else "draft"
        performAction("Updating status...") {
            val response = repository.publishAdvisory(id, status)
            if (response.status != "success") throw Exception(response.message)
            _actionCompleted.value = "Advisory status updated!"
        }
    }

    private fun performAction(loadingMessage: String, action: suspend () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            clearMessages()
            try {
                action()
                // On success, refresh the list
                loadAllAdvisories()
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
