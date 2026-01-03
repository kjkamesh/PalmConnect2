package com.simats.palmconnect.app.data.model

import com.google.gson.annotations.SerializedName

// Data class for the AI Planner's input JSON
data class PlannerRequest(
    @SerializedName("land_size") val landSize: Float,
    @SerializedName("tree_age") val treeAge: Int,
    @SerializedName("tree_count") val treeCount: Int,
    @SerializedName("soil_type") val soilType: String,
    @SerializedName("irrigation_type") val irrigationType: String,
    @SerializedName("farmer_category") val farmerCategory: String,
    @SerializedName("loan_amount") val loanAmount: Int,
    val insurance: Int, // 1 for Yes, 0 for No
    val subsidy: Int,
    @SerializedName("misconception_score") val misconceptionScore: Float,
    @SerializedName("trust_index") val trustIndex: Int
)

// Data class for the overall response from the PHP script
data class AiPlannerResponse(
    val status: String,
    @SerializedName("ai_result") val aiResult: AiResult?
)

// Data class for the nested "ai_result" object
data class AiResult(
    val status: String,
    @SerializedName("current_year_income") val currentYearIncome: Int,
    @SerializedName("risk_level") val riskLevel: String,
    @SerializedName("yearly_income_plan") val yearlyIncomePlan: List<String>,
    val advisory: List<String>
)
