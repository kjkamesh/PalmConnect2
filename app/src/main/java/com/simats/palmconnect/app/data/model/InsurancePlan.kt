
package com.simats.palmconnect.app.data.model

data class InsurancePlan(
    val id: Int,
    val name: String,
    val description: String,
    val provider: String,
    val premium_per_ha: String,
    val coverage_amount: String
)
