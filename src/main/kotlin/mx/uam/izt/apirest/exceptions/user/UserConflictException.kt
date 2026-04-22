package mx.uam.izt.apirest.exceptions.user

class UserConflictException(
    message: String? = null,
) : RuntimeException(message)