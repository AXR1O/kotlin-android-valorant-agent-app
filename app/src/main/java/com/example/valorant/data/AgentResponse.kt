package com.example.valorant.data

/**
 * Response model for Valorant Agent API calls
 *
 * @property status HTTP response status code
 * @property data List of Valorant Agent objects returned from API
 */
data class AgentResponse(
    val status: Int,
    val data: List<Agent>
)