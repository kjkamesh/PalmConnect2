package com.simats.palmconnect.app.data.remote

import com.simats.palmconnect.app.data.model.Advisory
import com.simats.palmconnect.app.data.model.ActivateSubscriptionResponse
import com.simats.palmconnect.app.data.model.CheckSubscriptionResponse
import com.simats.palmconnect.app.data.model.CreditProvider
import com.simats.palmconnect.app.data.model.DashboardResponse
import com.simats.palmconnect.app.data.model.InsurancePlan
import com.simats.palmconnect.app.data.model.Notification
import com.simats.palmconnect.app.data.model.PremiumPlansResponse
import com.simats.palmconnect.app.data.model.Scheme
import com.simats.palmconnect.app.data.model.SimpleSuccessResponse
import com.simats.palmconnect.app.data.model.SuccessResponse
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    @GET("kisanpalm_api/insurance_plans.php")
    suspend fun getInsurancePlans(@Query("lang") lang: String): List<InsurancePlan>

    @GET("kisanpalm_api/credit_providers.php")
    suspend fun getCreditProviders(): List<CreditProvider>

    @GET("kisanpalm_api/advisories.php")
    suspend fun getAdvisories(): SuccessResponse<List<Advisory>>

    @GET("kisanpalm_api/notifications.php")
    suspend fun getNotifications(): SuccessResponse<List<Notification>>

    @GET("kisanpalm_api/schemes.php")
    suspend fun getSchemes(): SuccessResponse<List<Scheme>>

    @GET("kisanpalm_api/premium_plans.php")
    suspend fun getPremiumPlans(): PremiumPlansResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/add_payment.php")
    suspend fun addPayment(
        @Field("user_id") userId: Int,
        @Field("plan_id") planId: Int,
        @Field("amount") amount: String,
        @Field("payment_method") paymentMethod: String,
        @Field("transaction_id") transactionId: String
    ): SimpleSuccessResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/activate_subscription.php")
    suspend fun activateSubscription(
        @Field("user_id") userId: Int,
        @Field("plan_id") planId: Int
    ): ActivateSubscriptionResponse

    @GET("kisanpalm_api/check_subscription.php")
    suspend fun checkSubscription(@Query("user_id") userId: Int): CheckSubscriptionResponse

    @GET("kisanpalm_api/dashboard.php")
    suspend fun getDashboardData(@Query("user_id") userId: Int): DashboardResponse
}
