package com.simats.palmconnect.app.data.remote

import com.simats.palmconnect.app.data.model.AiPlannerResponse
import com.simats.palmconnect.app.data.model.PlannerRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface PlannerApiService {
    @POST("kisanpalm_api/ai_planner.php")
    suspend fun getPlan(@Body request: PlannerRequest): AiPlannerResponse
}
