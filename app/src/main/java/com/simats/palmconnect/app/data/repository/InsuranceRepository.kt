package com.simats.palmconnect.app.data.repository

import com.simats.palmconnect.app.data.model.InsurancePlan
import com.simats.palmconnect.app.data.remote.ApiService

class InsuranceRepository(private val apiService: ApiService) {
    suspend fun getInsurancePlans(lang: String): List<InsurancePlan> {
        return apiService.getInsurancePlans(lang)
    }
}
