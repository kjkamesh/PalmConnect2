package com.simats.palmconnect.app.data.model

import com.google.gson.annotations.SerializedName

data class Scheme(
    val id: Int,
    @SerializedName("title_en") val titleEn: String,
    @SerializedName("title_te") val titleTe: String?,
    @SerializedName("title_ta") val titleTa: String?,
    @SerializedName("title_hi") val titleHi: String?,
    @SerializedName("description_en") val descriptionEn: String,
    @SerializedName("description_te") val descriptionTe: String?,
    @SerializedName("description_ta") val descriptionTa: String?,
    @SerializedName("description_hi") val descriptionHi: String?,
    @SerializedName("govt_type") val govtType: String,
    @SerializedName("benefit_label") val benefitLabel: String
)

data class SchemesResponse(
    val status: String,
    val data: List<Scheme>
)

data class SchemeApplication(
    @SerializedName("title_en") val title: String,
    val status: String,
    @SerializedName("applied_at") val appliedAt: String,
    val remarks: String?
)

data class MyApplicationsResponse(
    val status: String,
    val data: List<SchemeApplication>
)

data class ApplySchemeRequest(
    @SerializedName("scheme_id") val schemeId: Int,
    @SerializedName("user_id") val userId: Int,
    @SerializedName("land_area") val landArea: Float
)
