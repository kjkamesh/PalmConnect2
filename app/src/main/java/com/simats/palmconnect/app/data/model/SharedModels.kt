package com.simats.palmconnect.app.data.model

// Generic base response for simple success/error messages
data class BaseResponse(
    val status: String,
    val message: String
)

// --- Advisory-related Models (for older parts of the app) ---

data class SaveAdvisoryRequest(
    val userId: Int,
    val advisoryId: Int
)

data class SavedAdvisory(
    val title: String,
    val description: String,
    val savedAt: String
)

data class SavedAdvisoriesResponse(
    val status: String,
    val data: List<SavedAdvisory>
)

data class AdvisoryResponse(
    val status: String,
    val data: List<Advisory>
)

// --- Expert-related Models ---

data class Expert(
    val name: String,
    val role: String,
    val experienceYears: String,
    val phone: String,
    val whatsapp: String
)

data class ExpertsResponse(
    val status: String,
    val experts: List<Expert>
)
