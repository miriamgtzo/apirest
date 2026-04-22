package mx.uam.izt.apirest.dtos.product

import java.time.LocalDateTime
import java.util.UUID

data class ImageProductDto(
    val id: UUID? = null,
    val image_link: String? = null,
    val modified_at: LocalDateTime? = null,
)