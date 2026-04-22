package mx.uam.izt.apirest.dtos.user

import java.time.LocalDate

data class UpdateUserDto(
    val username: String? = null,
    val password: String? = null,
    val email: String? = null,
    val first_name: String? = null,
    val last_name: String? = null,
    val is_active: Boolean? = null,
    val is_superuser: Boolean? = null,
    val profile_picture: String? = null,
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