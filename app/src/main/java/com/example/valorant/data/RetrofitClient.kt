package com.example.valorant.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Singleton Retrofit client for Valorant API requests
 * Uses Gson converter to parse JSON responses to Kotlin objects
 */
object RetrofitClient {

    // Retrofit instance with base URL and Gson converter
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://valorant-api.com/") // Base URL for Valorant public API
        .addConverterFactory(GsonConverterFactory.create()) // Convert JSON to data models
        .build()

    // Exposed API service instance for making API calls
    val api: ValorantApi = retrofit.create(ValorantApi::class.java)
}