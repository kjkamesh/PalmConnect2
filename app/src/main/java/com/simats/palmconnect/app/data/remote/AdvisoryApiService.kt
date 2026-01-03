package com.simats.palmconnect.app.data.remote

import com.simats.palmconnect.app.data.model.AdvisoryActionResponse
import com.simats.palmconnect.app.data.model.AdvisoryListResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface AdvisoryApiService {

    // --- FARMER-FACING --- //

    @GET("kisanpalm_api/advisory_api.php?action=get_published_advisories")
    suspend fun getPublishedAdvisories(): AdvisoryListResponse

    // --- ADMIN-FACING --- //

    @GET("kisanpalm_api/advisory_api.php?action=admin_get_all_advisories")
    suspend fun getAllAdvisories(): AdvisoryListResponse

    @Multipart
    @POST("kisanpalm_api/advisory_api.php")
    suspend fun createAdvisory(
        @Part("action") action: RequestBody,
        @Part("title") title: RequestBody,
        @Part("content") content: RequestBody,
        @Part image: MultipartBody.Part?
    ): AdvisoryActionResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/advisory_api.php")
    suspend fun updateAdvisory(
        @Field("action") action: String = "admin_update_advisory",
        @Field("id") id: Int,
        @Field("title") title: String,
        @Field("content") content: String
    ): AdvisoryActionResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/advisory_api.php")
    suspend fun deleteAdvisory(
        @Field("action") action: String = "admin_delete_advisory",
        @Field("id") id: Int
    ): AdvisoryActionResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/advisory_api.php")
    suspend fun publishAdvisory(
        @Field("action") action: String = "admin_publish_advisory",
        @Field("id") id: Int,
        @Field("status") status: String
    ): AdvisoryActionResponse
}
