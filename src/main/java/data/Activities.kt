package data

import kotlinx.serialization.Serializable
import java.sql.Time

@Serializable
data class Activities(
    val activity_id: Int,
    val activityname: String? = null,
    val start_time: String? = null,
    val end_time: String? = null,
    val venue: String? = null,
    val info: String? = null,
    val status: String? = null
)
