package com.simats.palmconnect.app.data.model

import com.google.gson.annotations.SerializedName

data class PremiumPlan(
    val id: Int,
    val name: String,
    val price: String,
    @SerializedName("duration_days") val durationDays: Int
)

data class PremiumPlansResponse(
    val status: String,
    val data: List<PremiumPlan>
)

data class SimpleSuccessResponse(
    val status: String
)

data class ActivateSubscriptionResponse(
    val status: String,
    @SerializedName("valid_till") val validTill: String
)

data class CheckSubscriptionResponse(
    val premium: Boolean
)

data class WeeklyTip(
    val title: String,
    val description: String
)

data class DashboardResponse(
    val premium: Boolean,
    @SerializedName("weekly_tip") val weeklyTip: WeeklyTip?
)
