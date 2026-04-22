package mx.uam.izt.apirest.dtos.user

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class PasswordUserDto(
    @field:NotBlank(message = "La contraseña actual es obligatoria")
    val current_password: String,

    @field:NotBlank(message = "La nueva contraseña es obligatoria")
    @field:Size(min = 8, message = "La nueva contraseña debe tener al menos 8 caracteres")
    val new_password: String,

    @field:NotBlank(message = "La confirmación de contraseña es obligatoria")
    val confirm_password: String,
)