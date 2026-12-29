package com.example.valorant.data

import retrofit2.http.GET

/**
 * Retrofit API interface for Valorant public API endpoints
 * Defines all API methods to fetch Valorant-related data
 */
interface ValorantApi {

    /**
     * Fetch list of playable Valorant agents from API
     * @return AgentResponse containing status and list of Agent objects
     */
    @GET("v1/agents?isPlayableCharacter=true") // API endpoint for playable agents
    suspend fun getAgents(): AgentResponse
}