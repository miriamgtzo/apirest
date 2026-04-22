package mx.uam.izt.apirest.dtos.product

import jakarta.validation.constraints.DecimalMax
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size

data class CreateProductDto(
    @field:NotNull(message = "type no puede ser nulo")
    @field:NotBlank(message = "type no puede estar vacío")
    @field:Size(max = 10, message = "type debe tener 10 caracteres como máximo")
    val type: String,
    @field:NotNull(message = "name no puede ser nulo")
    @field:NotBlank(message = "name no puede estar vacío")
    @field:Size(max = 255, message = "name debe tener 255 caracteres como máximo")
    val name: String,
    @field:NotNull(message = "price no puede ser nulo")
    @field:DecimalMax(value = "999999.99", message = "price no puede ser mayor a 999999.99")
    val price: Float,
    @field:NotNull(message = "status no puede ser nulo")
    val status: Boolean,
    val description: String? = null,
    val product_key: String? = null,
    val image_link: String? = null,
)