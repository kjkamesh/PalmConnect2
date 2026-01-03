package com.simats.palmconnect.app.data.model

import com.google.gson.annotations.SerializedName

data class SuccessStory(
    val id: Int,
    val title: String,
    val story: String,
    @SerializedName("full_name")
    val fullName: String,
    val state: String,
    val status: String, // Added missing field
    @SerializedName("image_path")
    val imagePath: String?,
    @SerializedName("is_featured")
    val isFeatured: Int,
    @SerializedName("created_at")
    val createdAt: String // Added missing field
)

data class SuccessStoryResponse(
    val status: String,
    val data: List<SuccessStory>,
    val message: String? = null
)

data class SuccessStoryActionResponse(
    val status: String,
    val message: String
)
