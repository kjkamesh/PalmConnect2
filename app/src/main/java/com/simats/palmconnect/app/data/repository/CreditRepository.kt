package com.simats.palmconnect.app.data.repository

import com.simats.palmconnect.app.data.model.CreditProvider
import com.simats.palmconnect.app.data.remote.ApiService

class CreditRepository(private val apiService: ApiService) {
    suspend fun getCreditProviders(): List<CreditProvider> {
        return apiService.getCreditProviders()
    }
}
