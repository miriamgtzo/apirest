package mx.uam.izt.apirest.exceptions.auth

class InvalidTokenException(
    message: String? = "Token invalido",
) : RuntimeException(message)