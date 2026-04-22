package mx.uam.izt.apirest.dtos.product

data class UpdateProductDto(
    val type: String? = null,
    val name: String? = null,
    val price: Float? = null,
    val status: Boolean? = null,
    val description: String? = null,
    val product_key: String? = null,
    val image_link: String? = null,
)