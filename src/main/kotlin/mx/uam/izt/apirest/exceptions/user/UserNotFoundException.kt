package mx.uam.izt.apirest.exceptions.user

class UserNotFoundException(
    message: String? = null,
) : RuntimeException(message)