package mx.uam.izt.apirest.dtos.user

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Past
import jakarta.validation.constraints.Size
import java.time.LocalDate

data class CreateUserDto(
    @field:NotNull(message = "username no puede ser nulo")
    @field:NotBlank(message = "username no puede estar vacío")
    @field:Size(min = 3, max = 20, message = "El nombre de usuario debe tener entre 3 y 20 caracteres")
    var username: String,

    @field:NotNull(message = "password no puede ser nulo")
    @field:NotBlank(message = "password no puede estar vacía")
    var password: String,

    @field:Email(message = "email no tiene un formato válido")
    @field:NotBlank(message = "email no puede estar vacío")
    var email: String? = null,

    @field:NotNull(message = "first_name no puede ser nulo")
    @field:NotBlank(message = "first_name no puede estar vacío")
    var first_name: String,

    @field:NotNull(message = "last_name no puede ser nulo")
    @field:NotBlank(message = "last_name no puede estar vacío")
    var last_name: String,

    @field:NotNull(message = "is_active no puede estar vacío")
    var is_active: Boolean,

    @field:NotNull(message = "is_superuser no puede estar vacío")
    var is_superuser: Boolean,

    var profile_picture: String? = null,
    var nationality: String? = null,
    var occupation: String? = null,

    @field:Past(message = "La fecha de nacimiento debe ser en el pasado")
    var date_of_birth: LocalDate? = null,

    var contact_phone_number: String? = null,
    
    var gender: String? = null,

    var address: String? = null,

    var address_number: String? = null,

    var address_interior_number: String? = null,

    var address_complement: String? = null,

    var address_neighborhood: String? = null,

    var address_zip_code: String? = null,

    var address_city: String? = null,

    var address_state: String? = null,
    
    var role: String? = null,
)