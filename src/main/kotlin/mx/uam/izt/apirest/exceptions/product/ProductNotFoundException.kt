package mx.uam.izt.apirest.exceptions.product

class ProductNotFoundException(
    message: String? = null,
) : RuntimeException(message)