package com.simats.palmconnect.app.data.model

data class NotificationResponse(
    val notifications: List<Notification>
)

data class Notification(
    val id: Int,
    val title: String,
    val message: String,
    val timestamp: String
)
