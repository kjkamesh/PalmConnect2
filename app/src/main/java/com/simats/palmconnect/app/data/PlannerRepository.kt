package com.simats.palmconnect.app.data

import com.simats.palmconnect.app.data.model.PlannerRequest
import com.simats.palmconnect.app.data.remote.ApiClient
import com.simats.palmconnect.app.data.remote.PlannerApiService

class PlannerRepository(
    private val plannerApiService: PlannerApiService = ApiClient.plannerInstance
) {
    suspend fun getPlan(request: PlannerRequest) = plannerApiService.getPlan(request)
}
