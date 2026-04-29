package data

import kotlinx.serialization.Serializable

@Serializable
data class Semester(
val semester_id: Int,
val semester_name: String,
val start_date: String,
val end_date: String,
val status: String
)