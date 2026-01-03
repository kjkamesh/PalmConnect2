package com.simats.palmconnect.app.data.remote

import com.simats.palmconnect.app.data.model.Story
import com.simats.palmconnect.app.data.model.SuccessResponse
import com.simats.palmconnect.app.data.model.SuccessStoryActionResponse
import com.simats.palmconnect.app.data.model.SuccessStoryResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query

interface StoryApiService {

    @GET("kisanpalm_api/stories_api.php")
    suspend fun getApprovedStories(
        @Query("action") action: String = "get_approved_stories"
    ): SuccessResponse<List<Story>>

    @GET("kisanpalm_api/stories_api.php")
    suspend fun getMyStories(
        @Query("action") action: String = "get_my_stories",
        @Query("user_id") userId: Int
    ): SuccessResponse<List<Story>>

    @Multipart
    @POST("kisanpalm_api/stories_api.php")
    suspend fun submitStory(
        @Part("action") action: RequestBody,
        @Part("userId") userId: RequestBody,
        @Part("title") title: RequestBody,
        @Part("story") story: RequestBody,
        @Part image: MultipartBody.Part?
    ): SuccessResponse<String>

    @GET("kisanpalm_api/stories_api.php")
    suspend fun getAdminSuccessStories(
        @Query("action") action: String = "admin_get_stories",
        @Query("tab") tab: String
    ): SuccessStoryResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/stories_api.php")
    suspend fun updateSuccessStoryStatus(
        @Field("action") action: String = "admin_update_status",
        @Field("id") id: Int,
        @Field("status") status: String
    ): SuccessStoryActionResponse

    @FormUrlEncoded
    @POST("kisanpalm_api/stories_api.php")
    suspend fun featureSuccessStory(
        @Field("action") action: String = "admin_feature_story",
        @Field("id") id: Int,
        @Field("value") value: Int
    ): SuccessStoryActionResponse
}
