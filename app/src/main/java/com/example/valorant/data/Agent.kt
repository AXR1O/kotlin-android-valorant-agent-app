package com.example.valorant.data

import java.io.Serializable

/**
 * Valorant Agent model (Serializable for component transfer)
 *
 * @property uuid Unique agent ID
 * @property displayName Agent's official name
 * @property description Agent's background (nullable)
 * @property displayIcon URL of agent's icon (nullable)
 * @property fullPortrait URL of agent's portrait (nullable)
 * @property role Agent's gameplay role (nullable)
 */
data class Agent(
    val uuid: String,
    val displayName: String,
    val description: String?,
    val displayIcon: String?,
    val fullPortrait: String?,
    val role: Role?
) : Serializable

/**
 * Valorant Agent role model
 *
 * @property displayName Role name (e.g., Duelist)
 * @property description Role explanation (nullable)
 */
data class Role(
    val displayName: String?,
    val description: String?
) : Serializable