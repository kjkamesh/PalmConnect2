
package com.simats.palmconnect.app.data.model

data class CreditProvider(
    val bank_name: String,
    val loan_type: String,
    val interest_rate: Double,
    val eligibility: String,
    val apply_url: String
)
