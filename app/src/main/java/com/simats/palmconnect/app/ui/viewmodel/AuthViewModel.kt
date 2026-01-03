package com.simats.palmconnect.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.simats.palmconnect.app.data.AuthRepository
import com.simats.palmconnect.app.data.model.ActivateSubscriptionResponse
import com.simats.palmconnect.app.data.model.DashboardResponse
import com.simats.palmconnect.app.data.model.ForgotPasswordResponse
import com.simats.palmconnect.app.data.model.LoginResponse
import com.simats.palmconnect.app.data.model.Notification
import com.simats.palmconnect.app.data.model.PremiumPlan
import com.simats.palmconnect.app.data.model.RegisterResponse
import com.simats.palmconnect.app.data.model.Scheme
import com.simats.palmconnect.app.data.model.SchemeApplication
import com.simats.palmconnect.app.data.model.SimpleSuccessResponse
import com.simats.palmconnect.app.data.model.Story
import com.simats.palmconnect.app.data.model.SuccessResponse
import com.simats.palmconnect.app.data.model.UpdateProfileResponse
import java.io.File
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: AuthRepository = AuthRepository()) : ViewModel() {

    private val _registrationState = MutableStateFlow<Result<RegisterResponse>?>(null)
    val registrationState: StateFlow<Result<RegisterResponse>?> = _registrationState

    private val _loginState = MutableStateFlow<Result<LoginResponse>?>(null)
    val loginState: StateFlow<Result<LoginResponse>?> = _loginState

    private val _adminLoginState = MutableStateFlow<Result<LoginResponse>?>(null)
    val adminLoginState: StateFlow<Result<LoginResponse>?> = _adminLoginState

    private val _token = MutableStateFlow<String?>(null)
    val token: StateFlow<String?> = _token

    private val _profileUpdateState = MutableStateFlow<Result<UpdateProfileResponse>?>(null)
    val profileUpdateState: StateFlow<Result<UpdateProfileResponse>?> = _profileUpdateState

    private val _forgotPasswordState = MutableStateFlow<Result<ForgotPasswordResponse>?>(null)
    val forgotPasswordState: StateFlow<Result<ForgotPasswordResponse>?> = _forgotPasswordState

    private val _userName = MutableStateFlow<String?>(null)
    val userName: StateFlow<String?> = _userName

    private val _email = MutableStateFlow<String?>(null)
    val email: StateFlow<String?> = _email

    private val _loginResponse = MutableStateFlow<LoginResponse?>(null)
    val loginResponse: StateFlow<LoginResponse?> = _loginResponse

    private val _state = MutableStateFlow<String?>(null)
    val state: StateFlow<String?> = _state

    private val _district = MutableStateFlow<String?>(null)
    val district: StateFlow<String?> = _district

    private val _village = MutableStateFlow<String?>(null)
    val village: StateFlow<String?> = _village

    private val _landSize = MutableStateFlow<String?>(null)
    val landSize: StateFlow<String?> = _landSize

    private val _soilType = MutableStateFlow<String?>(null)
    val soilType: StateFlow<String?> = _soilType

    private val _irrigationType = MutableStateFlow<String?>(null)
    val irrigationType: StateFlow<String?> = _irrigationType

    private val _notifications = MutableStateFlow<List<Notification>>(emptyList())
    val notifications: StateFlow<List<Notification>> = _notifications

    private val _schemes = MutableStateFlow<List<Scheme>>(emptyList())
    val schemes: StateFlow<List<Scheme>> = _schemes

    private val _myApplications = MutableStateFlow<List<SchemeApplication>>(emptyList())
    val myApplications: StateFlow<List<SchemeApplication>> = _myApplications

    private val _stories = MutableStateFlow<List<Story>>(emptyList())
    val stories: StateFlow<List<Story>> = _stories

    private val _myStories = MutableStateFlow<List<Story>>(emptyList())
    val myStories: StateFlow<List<Story>> = _myStories

    private val _approvedStories = MutableStateFlow<List<Story>>(emptyList())
    val approvedStories: StateFlow<List<Story>> = _approvedStories

    private val _submitStoryState = MutableStateFlow<Result<SuccessResponse<String>>?>(null)
    val submitStoryState: StateFlow<Result<SuccessResponse<String>>?> = _submitStoryState

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // For premium plans screen
    private val _premiumPlans = MutableStateFlow<List<PremiumPlan>>(emptyList())
    val premiumPlans: StateFlow<List<PremiumPlan>> = _premiumPlans

    // For payment and subscription flow
    private val _paymentState = MutableStateFlow<Result<SimpleSuccessResponse>?>(null)
    val paymentState: StateFlow<Result<SimpleSuccessResponse>?> = _paymentState

    private val _subscriptionState = MutableStateFlow<Result<ActivateSubscriptionResponse>?>(null)
    val subscriptionState: StateFlow<Result<ActivateSubscriptionResponse>?> = _subscriptionState

    // For app-wide premium status
    private val _isPremium = MutableStateFlow(false)
    val isPremium: StateFlow<Boolean> = _isPremium

    // For dashboard
    private val _dashboardData = MutableStateFlow<DashboardResponse?>(null)
    val dashboardData: StateFlow<DashboardResponse?> = _dashboardData

    fun clearError() {
        _error.value = null
    }

    fun register(name: String, email: String, phone: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.register(name, email, phone, password)
                _registrationState.value = Result.success(response)
            } catch (e: Exception) {
                _registrationState.value = Result.failure(e)
                _error.value = "Registration failed: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.login(email, password)
                if (response.status == "success") {
                    _userName.value = response.name
                    _email.value = email
                    _loginResponse.value = response
                    if (response.isProfileComplete) {
                        getProfile(response.userId)
                    }
                    checkSubscription(response.userId)
                }
                _loginState.value = Result.success(response)
            } catch (e: Exception) {
                _loginState.value = Result.failure(e)
                _error.value = "Login failed: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun adminLogin(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.adminLogin(email, password)
                if (response.status == "success") {
                    _token.value = response.token
                }
                _adminLoginState.value = Result.success(response)
            } catch (e: Exception) {
                _adminLoginState.value = Result.failure(e)
                _error.value = "Admin login failed: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateProfile(userId: Int, name: String, state: String, district: String, village: String, landSize: String, soilType: String, irrigationType: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.updateProfile(userId, name, state, district, village, landSize, soilType, irrigationType)
                if (response.status == "success") {
                    _userName.value = name
                    _state.value = state
                    _district.value = district
                    _village.value = village
                    _landSize.value = landSize
                    _soilType.value = soilType
                    _irrigationType.value = irrigationType
                }
                _profileUpdateState.value = Result.success(response)
            } catch (e: Exception) {
                _profileUpdateState.value = Result.failure(e)
                _error.value = "Profile update failed: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun forgotPassword(email: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.forgotPassword(email)
                _forgotPasswordState.value = Result.success(response)
            } catch (e: Exception) {
                _forgotPasswordState.value = Result.failure(e)
                _error.value = "Forgot password failed: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getProfile(userId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val profileResponse = repository.getProfile(userId)
                if (profileResponse.status == "success") {
                    val profileData = profileResponse.data
                    _userName.value = profileData.name
                    _state.value = profileData.state
                    _district.value = profileData.district
                    _village.value = profileData.village
                    _landSize.value = profileData.landSize
                    _soilType.value = profileData.soilType
                    _irrigationType.value = profileData.irrigationType
                }
            } catch (e: Exception) {
                _error.value = "Failed to get profile: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getNotifications(userId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getNotifications(userId)
                _notifications.value = response.notifications
            } catch (e: Exception) {
                _error.value = "Failed to get notifications: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getSchemes(state: String, lang: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getSchemes(state, lang)
                if (response.status == "success") {
                    _schemes.value = response.data
                }
            } catch (e: Exception) {
                _error.value = "Failed to load schemes: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun applyForScheme(schemeId: Int, userId: Int, landArea: Float) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.applyForScheme(schemeId, userId, landArea)
            } catch (e: Exception) {
                _error.value = "Failed to apply for scheme: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getMyApplications(userId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getMyApplications(userId)
                if (response.status == "success") {
                    _myApplications.value = response.data
                }
            } catch (e: Exception) {
                _error.value = "Failed to get applications: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getStories() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getStories()
                if (response.status == "success") {
                    _stories.value = response.data
                }
            } catch (e: Exception) {
                _error.value = "Failed to load stories: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getMyStories(userId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getMyStories(userId)
                if (response.status == "success") {
                    _myStories.value = response.data
                }
            } catch (e: Exception) {
                _error.value = "Failed to load stories: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getApprovedStories() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getApprovedStories()
                if (response.status == "success") {
                    _approvedStories.value = response.data
                }
            } catch (e: Exception) {
                _error.value = "Failed to load stories: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun submitStory(userId: Int, title: String, story: String, image: File?) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.submitStory(userId, title, story, image)
                _submitStoryState.value = Result.success(response)
            } catch (e: Exception) {
                _submitStoryState.value = Result.failure(e)
                _error.value = "Failed to submit story: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun resetSubmitStoryState() {
        _submitStoryState.value = null
    }

    fun getPremiumPlans() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getPremiumPlans()
                if (response.status == "success") {
                    _premiumPlans.value = response.data
                }
            } catch (e: Exception) {
                _error.value = "Failed to load premium plans: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun purchaseSubscription(userId: Int, plan: PremiumPlan, paymentMethod: String, transactionId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                // Step 1: Add payment
                val paymentResponse = repository.addPayment(userId, plan.id, plan.price, paymentMethod, transactionId)
                _paymentState.value = Result.success(paymentResponse)

                // Step 2: Activate subscription if payment was successful
                if (paymentResponse.status == "success") {
                    val subscriptionResponse = repository.activateSubscription(userId, plan.id)
                    _subscriptionState.value = Result.success(subscriptionResponse)
                    // Update premium status immediately
                    if (subscriptionResponse.status == "success") {
                        _isPremium.value = true
                    }
                }
            } catch (e: Exception) {
                _paymentState.value = Result.failure(e)
                _subscriptionState.value = Result.failure(e) // Also fail subscription
                _error.value = "Subscription purchase failed: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun checkSubscription(userId: Int) {
        viewModelScope.launch {
            // No loading indicator for this as it can be a background check
            try {
                val response = repository.checkSubscription(userId)
                _isPremium.value = response.premium
            } catch (e: Exception) {
                _isPremium.value = false // Default to false on error
                _error.value = "Failed to check subscription status: ${e.message}"
            }
        }
    }

    fun getDashboardData(userId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getDashboardData(userId)
                _dashboardData.value = response
                _isPremium.value = response.premium
            } catch (e: Exception) {
                _error.value = "Failed to load dashboard data: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun logout() {
        _loginState.value = null
        _adminLoginState.value = null
        _userName.value = null
        _email.value = null
        _loginResponse.value = null
        _isPremium.value = false
        _token.value = null
    }
}
