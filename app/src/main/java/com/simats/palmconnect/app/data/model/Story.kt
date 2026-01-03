package com.simats.palmconnect.app.data.model

data class Story(
    val id: Int,
    val title: String,
    val story: String,
    val image_path: String,
    val name: String,
    val created_at: String,
    val status: String? = null,
    val admin_remarks: String? = null
)
