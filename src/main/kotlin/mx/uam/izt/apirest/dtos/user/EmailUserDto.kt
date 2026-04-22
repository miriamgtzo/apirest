package mx.uam.izt.apirest.dtos.user

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class EmailUserDto(
    @field:NotBlank(message = "El email no puede estar vacío")
    @field:Email(message = "El email no tiene un formato válido")
    val email: String,
)