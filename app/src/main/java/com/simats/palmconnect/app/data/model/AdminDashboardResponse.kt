package com.simats.palmconnect.app.data.model

import com.google.gson.annotations.SerializedName

data class AdminDashboardResponse(
    val status: String,
    val data: AdminDashboardData
)

data class AdminDashboardData(
    @SerializedName("total_farmers")
    val totalFarmers: Int,
    @SerializedName("active_farms")
    val activeFarms: Int,
    @SerializedName("high_risk_farmers")
    val highRiskFarmers: Int,
    val subsidies: String
)
