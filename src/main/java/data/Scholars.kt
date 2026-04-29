package data

import kotlinx.serialization.Serializable

@Serializable
data class Scholars(
    val userId: Int,
    val firstName: String,
    val lastName: String,
    val barangay: String,
    val iskolarno: String
)
