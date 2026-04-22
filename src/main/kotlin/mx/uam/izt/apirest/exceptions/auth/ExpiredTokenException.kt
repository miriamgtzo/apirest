package mx.uam.izt.apirest.exceptions.auth

class ExpiredTokenException(
    message: String? = "Token expirado",
) : RuntimeException(message)