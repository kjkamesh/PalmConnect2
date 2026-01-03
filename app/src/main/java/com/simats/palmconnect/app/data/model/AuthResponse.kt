package com.simats.palmconnect.app.data.model

import com.google.gson.annotations.SerializedName

data class RegisterResponse(
    val status: String,
    val message: String
)

data class LoginResponse(
    val status: String,
    @SerializedName("user_id") val userId: Int,
    val name: String,
    val language: String,
    @SerializedName("is_admin") val isAdmin: Boolean,
    @SerializedName("is_profile_complete") val isProfileComplete: Boolean,
    val message: String,
    val token: String?
)

data class UpdateProfileResponse(
    val status: String,
    val message: String
)

data class ForgotPasswordResponse(
    val status: String,
    val message: String
)

data class GetProfileResponse(
    val status: String,
    val data: ProfileData
)

data class ProfileData(
    val name: String,
    val state: String,
    val district: String,
    val village: String,
    @SerializedName("land_size") val landSize: String,
    @SerializedName("soil_type") val soilType: String,
    @SerializedName("irrigation_type") val irrigationType: String
)
