package com.simats.palmconnect.app.data.model

import com.google.gson.annotations.SerializedName

// Represents a single advisory item
data class Advisory(
    val id: Int,
    val title: String,
    val content: String,
    @SerializedName("image_path")
    val imagePath: String?,
    val status: String,
    @SerializedName("created_at")
    val createdAt: String
)

// Wrapper for API responses that return a list of advisories
data class AdvisoryListResponse(
    val status: String,
    val data: List<Advisory>,
    val message: String? = null
)

// Wrapper for simple success/error messages from actions (create, update, delete)
data class AdvisoryActionResponse(
    val status: String,
    val message: String
)
