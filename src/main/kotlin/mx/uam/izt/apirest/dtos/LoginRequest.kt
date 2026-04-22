package mx.uam.izt.apirest.dtos

import jakarta.validation.constraints.NotBlank
import org.jetbrains.annotations.NotNull

data class LoginRequest(
    @field:NotNull
    @field:NotBlank
    val username: String,
    @field:NotNull
    @field:NotBlank
    val password: String
)