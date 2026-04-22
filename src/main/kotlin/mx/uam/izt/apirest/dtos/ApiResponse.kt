package mx.uam.izt.apirest.dtos

data class ApiResponse(
    val code: Int,
    val message: String,
    val value: Any?,
)