package mx.uam.izt.apirest.dtos

import jakarta.validation.constraints.NotNull

data class TokenRequest(
    @field:NotNull(message = "token no puede ser nulo")
    val token: String,
)
