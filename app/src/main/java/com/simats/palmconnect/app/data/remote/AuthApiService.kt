package com.simats.palmconnect.app.data.remote

import com.simats.palmconnect.app.data.model.AdminDashboardResponse
import com.simats.palmconnect.app.data.model.ApplySchemeRequest
import com.simats.palmconnect.app.data.model.BaseResponse
import com.simats.palmconnect.app.data.model.ExpertsResponse
import com.simats.palmconnect.app.data.model.ForgotPasswordResponse
import com.simats.palmconnect.app.data.model.GetProfileResponse
import com.simats.palmconnect.app.data.model.LoginResponse
import com.simats.palmconnect.app.data.model.MyApplicationsResponse
import com.simats.palmconnect.app.data.model.NotificationResponse
import com.simats.palmconnect.app.data.model.RegisterResponse
import com.simats.palmconnect.app.data.model.SavedAdvisoriesResponse
import com.simats.palmconnect.app.data.model.SchemesResponse
import com.simats.palmconnect.app.data.model.UpdateProfileResponse
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface AuthApiService {

    @FormUrlEncoded
    @POST("kisanpalm_api/Farmer_auth.php")
    suspend fun register(
        @Field("action") action: String = "register",
        @Field("name") name: String,
        @Field("email") email: String,
        @Field("phone") phone: String,
        @Field("password") password: String
    ): RegisterResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/Farmer_auth.php")
    suspend fun login(
        @Field("action") action: String = "login",
        @Field("email") email: String,
        @Field("password") password: String
    ): LoginResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/Farmer_auth.php")
    suspend fun adminLogin(
        @Field("action") action: String = "admin_login",
        @Field("email") email: String,
        @Field("password") password: String
    ): LoginResponse

    @GET("kisanpalm_api/admin_dashboard.php")
    suspend fun getAdminDashboard(): AdminDashboardResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/Farmer_auth.php")
    suspend fun updateProfile(
        @Field("action") action: String = "complete_profile",
        @Field("userId") userId: Int,
        @Field("name") name: String,
        @Field("state") state: String,
        @Field("district") district: String,
        @Field("village") village: String,
        @Field("land_size") landSize: String,
        @Field("soil_type") soilType: String,
        @Field("irrigation_type") irrigationType: String
    ): UpdateProfileResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/Farmer_auth.php")
    suspend fun forgotPassword(
        @Field("action") action: String = "forgot_password",
        @Field("email") email: String
    ): ForgotPasswordResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/user_actions.php")
    suspend fun getProfile(
        @Field("action") action: String = "get_profile",
        @Field("userId") userId: Int
    ): GetProfileResponse

    @GET("kisanpalm_api/send_notification.php")
    suspend fun getNotifications(@Query("user_id") userId: Int): NotificationResponse

    @GET("kisanpalm_api/schemes.php")
    suspend fun getSchemes(
        @Query("state") state: String,
        @Query("lang") lang: String
    ): SchemesResponse

    @POST("kisanpalm_api/apply_scheme.php")
    suspend fun applyForScheme(@Field("body") request: ApplySchemeRequest): MyApplicationsResponse

    @GET("kisanpalm_api/my_scheme_applications.php")
    suspend fun getMyApplications(@Query("user_id") userId: Int): MyApplicationsResponse

    // Restored functions
    @GET("kisanpalm_api/local_experts.php")
    suspend fun getLocalExperts(
        @Query("state") state: String,
        @Query("district") district: String
    ): ExpertsResponse

    @GET("kisanpalm_api/get_saved_advisories.php")
    suspend fun getSavedAdvisories(@Query("user_id") userId: Int): SavedAdvisoriesResponse
}
