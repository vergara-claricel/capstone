package data

import kotlinx.serialization.Serializable

@Serializable
data class Users(
    val id: Int,
    val username: String,
    val password: String,
    val role: String?
)
