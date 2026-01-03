package com.simats.palmconnect.app.data.model

data class SuccessResponse<T>(
    val status: String,
    val data: T
)
