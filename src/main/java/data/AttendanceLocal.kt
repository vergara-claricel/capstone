package data

import kotlinx.serialization.Serializable


@Serializable
data class AttendanceLocal(
    val activityid: Int,
    val scholar_id: String,
    val date: String,
    val timein: String? = null,
    val timeout: String? = null,
    val attendance_status: String?= "absent",
    val scanned_by: Int?= null,
    val synced: String? = "pending"
)
