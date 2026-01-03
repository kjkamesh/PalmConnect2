package com.simats.palmconnect.app.data.remote

import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    private const val BASE_URL = "http://100.115.92.198/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val gson = GsonBuilder()
        .setLenient()
        .create()

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    val instance: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }

    val authInstance: AuthApiService by lazy {
        retrofit.create(AuthApiService::class.java)
    }

    val plannerInstance: PlannerApiService by lazy {
        retrofit.create(PlannerApiService::class.java)
    }

    val storyInstance: StoryApiService by lazy {
        retrofit.create(StoryApiService::class.java)
    }

    val advisoryInstance: AdvisoryApiService by lazy {
        retrofit.create(AdvisoryApiService::class.java)
    }
}
