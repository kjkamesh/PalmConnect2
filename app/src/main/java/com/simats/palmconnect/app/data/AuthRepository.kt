package com.simats.palmconnect.app.data

import com.simats.palmconnect.app.data.model.ApplySchemeRequest
import com.simats.palmconnect.app.data.remote.AdvisoryApiService
import com.simats.palmconnect.app.data.remote.AuthApiService
import com.simats.palmconnect.app.data.remote.ApiClient
import com.simats.palmconnect.app.data.remote.ApiService
import com.simats.palmconnect.app.data.remote.StoryApiService
import java.io.File
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody

class AuthRepository(
    private val apiService: ApiService = ApiClient.instance,
    private val authApiService: AuthApiService = ApiClient.authInstance,
    private val storyApiService: StoryApiService = ApiClient.storyInstance,
    private val advisoryApiService: AdvisoryApiService = ApiClient.advisoryInstance
) {

    suspend fun register(name: String, email: String, phone: String, password: String) = authApiService.register(name = name, email = email, phone = phone, password = password)

    suspend fun login(email: String, password: String) = authApiService.login(email = email, password = password)

    suspend fun adminLogin(email: String, password: String) = authApiService.adminLogin(email = email, password = password)

    suspend fun getAdminDashboard() = authApiService.getAdminDashboard()

    suspend fun updateProfile(userId: Int, name: String, state: String, district: String, village: String, landSize: String, soilType: String, irrigationType: String) = authApiService.updateProfile(userId = userId, name = name, state = state, district = district, village = village, landSize = landSize, soilType = soilType, irrigationType = irrigationType)

    suspend fun forgotPassword(email: String) = authApiService.forgotPassword(email = email)

    suspend fun getProfile(userId: Int) = authApiService.getProfile(userId = userId)

    suspend fun getNotifications(userId: Int) = authApiService.getNotifications(userId = userId)

    suspend fun getSchemes(state: String, lang: String) = authApiService.getSchemes(state, lang)

    suspend fun applyForScheme(schemeId: Int, userId: Int, landArea: Float) = authApiService.applyForScheme(ApplySchemeRequest(schemeId, userId, landArea))

    suspend fun getMyApplications(userId: Int) = authApiService.getMyApplications(userId)

    suspend fun getStories() = storyApiService.getApprovedStories()

    suspend fun getMyStories(userId: Int) = storyApiService.getMyStories(userId = userId)

    suspend fun getApprovedStories() = storyApiService.getApprovedStories()

    suspend fun submitStory(userId: Int, title: String, story: String, image: File?) = storyApiService.submitStory(
        action = "submit_story".toRequestBody("text/plain".toMediaTypeOrNull()),
        userId = userId.toString().toRequestBody("text/plain".toMediaTypeOrNull()),
        title = title.toRequestBody("text/plain".toMediaTypeOrNull()),
        story = story.toRequestBody("text/plain".toMediaTypeOrNull()),
        image = image?.let {
            val requestFile = it.asRequestBody("image/*".toMediaTypeOrNull())
            MultipartBody.Part.createFormData("story_image", it.name, requestFile)
        }
    )

    suspend fun getPremiumPlans() = apiService.getPremiumPlans()

    suspend fun addPayment(userId: Int, planId: Int, amount: String, paymentMethod: String, transactionId: String) =
        apiService.addPayment(userId, planId, amount, paymentMethod, transactionId)

    suspend fun activateSubscription(userId: Int, planId: Int) = apiService.activateSubscription(userId, planId)

    suspend fun checkSubscription(userId: Int) = apiService.checkSubscription(userId)

    suspend fun getDashboardData(userId: Int) = apiService.getDashboardData(userId)

    suspend fun getAdminSuccessStories(tab: String) = storyApiService.getAdminSuccessStories(tab = tab)

    suspend fun updateSuccessStoryStatus(id: Int, status: String) = storyApiService.updateSuccessStoryStatus(id = id, status = status)

    suspend fun featureSuccessStory(id: Int, value: Int) = storyApiService.featureSuccessStory(id = id, value = value)

    // Advisory functions
    suspend fun getPublishedAdvisories() = advisoryApiService.getPublishedAdvisories()

    suspend fun getAllAdvisories() = advisoryApiService.getAllAdvisories()

    suspend fun createAdvisory(title: String, content: String, image: File?) = advisoryApiService.createAdvisory(
        action = "admin_create_advisory".toRequestBody("text/plain".toMediaTypeOrNull()),
        title = title.toRequestBody("text/plain".toMediaTypeOrNull()),
        content = content.toRequestBody("text/plain".toMediaTypeOrNull()),
        image = image?.let {
            val requestFile = it.asRequestBody("image/*".toMediaTypeOrNull())
            MultipartBody.Part.createFormData("image", it.name, requestFile)
        }
    )

    suspend fun updateAdvisory(id: Int, title: String, content: String) = advisoryApiService.updateAdvisory(id = id, title = title, content = content)

    suspend fun deleteAdvisory(id: Int) = advisoryApiService.deleteAdvisory(id = id)

    suspend fun publishAdvisory(id: Int, status: String) = advisoryApiService.publishAdvisory(id = id, status = status)

    // Restored functions
    suspend fun getLocalExperts(state: String, district: String) = authApiService.getLocalExperts(state, district)

    suspend fun getSavedAdvisories(userId: Int) = authApiService.getSavedAdvisories(userId)
}
