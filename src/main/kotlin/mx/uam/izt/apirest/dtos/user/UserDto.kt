package mx.uam.izt.apirest.dtos.user

import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

data class UserDto(
    val id: UUID,
    val username: String,
    val email: String? = null,
    val first_name: String,
    val last_name: String,
    val is_active: Boolean,
    val is_superuser: Boolean,
    val date_joined: LocalDateTime,
    val created_at: LocalDateTime,
    val modified_at: LocalDateTime,
    val is_deleted: Boolean,
    val deleted_at: LocalDateTime? = null,
    val profile_picture: String? = null,
    val email_verified: Boolean,
    val email_verified_at: LocalDateTime? = null,
    val nationality: String? = null,
    val occupation: String? = null,
    val date_of_birth: LocalDate? = null,
    val contact_phone_number: String? = null,
    val gender: String? = null,
    val address: String? = null,
    val address_number: String? = null,
    val address_interior_number: String? = null,
    val address_complement: String? = null,
    val address_neighborhood: String? = null,
    val address_zip_code: String? = null,
    val address_city: String? = null,
    val address_state: String? = null,
    val role: String? = null,
)