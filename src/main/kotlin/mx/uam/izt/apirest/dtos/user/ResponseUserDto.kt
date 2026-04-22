package mx.uam.izt.apirest.dtos.user

import java.util.UUID

data class ResponseUserDto(
    val id: UUID,
    val username: String,
    val email: String? = null,
    val first_name: String,
    val last_name: String,
    val is_active: Boolean,
    val role: String? = null,
)