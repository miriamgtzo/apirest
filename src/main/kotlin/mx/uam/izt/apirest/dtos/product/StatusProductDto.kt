package mx.uam.izt.apirest.dtos.product

import java.time.LocalDateTime
import java.util.UUID

data class StatusProductDto(
    val id: UUID,
    val status: Boolean,
    val modified_at: LocalDateTime,
)