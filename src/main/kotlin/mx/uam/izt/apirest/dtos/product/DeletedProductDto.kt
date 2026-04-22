package mx.uam.izt.apirest.dtos.product

import java.time.LocalDateTime
import java.util.UUID

data class DeletedProductDto(
    val id: UUID,
    val is_deleted: Boolean,
    val deleted_at: LocalDateTime?,
)