package mx.uam.izt.apirest.exceptions.user

import mx.uam.izt.apirest.dtos.ApiResponse
import mx.uam.izt.apirest.utils.ResponseUtil
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

/**
 * Manejador global de excepciones para los errores relacionados con el usuario.
 * Esta clase captura excepciones específicas de usuarios y genera respuestas adecuadas
 * para el cliente con el formato de error.
 */
@RestControllerAdvice
class HandlerUserException {
    /**
     * Maneja la excepción [UserInvalidDataException] cuando los datos proporcionados para el usuario
     * son inválidos.
     *
     * @param e La excepción lanzada cuando los datos del usuario no son válidos.
     * @return Una respuesta con el código de estado HTTP 400 (Bad Request) y un mensaje de error.
     */
    @ExceptionHandler(UserInvalidDataException::class)
    fun handleInvalidUserDataException(e: UserInvalidDataException): ResponseEntity<ApiResponse> =
        ResponseUtil.buildErrorResponse(HttpStatus.BAD_REQUEST, e.message ?: "Datos inválidos")

    /**
     * Maneja la excepción [UserNotFoundException] cuando no se encuentra un usuario con los parámetros dados.
     *
     * @param e La excepción lanzada cuando no se encuentra el usuario solicitado.
     * @return Una respuesta con el código de estado HTTP 404 (Not Found) y un mensaje de error.
     */
    @ExceptionHandler(UserNotFoundException::class)
    fun handleUserNotFoundException(e: UserNotFoundException): ResponseEntity<ApiResponse> =
        ResponseUtil.buildErrorResponse(HttpStatus.NOT_FOUND, "Usuario no encontrado")

    /**
     * Maneja la excepción [UserConflictException] cuando hay un conflicto con el nombre de usuario o el correo
     * electrónico (por ejemplo, cuando ya están registrados).
     *
     * @param e La excepción lanzada cuando se detecta un conflicto en los datos de usuario.
     * @return Una respuesta con el código de estado HTTP 409 (Conflict) y un mensaje de error.
     */
    @ExceptionHandler(UserConflictException::class)
    fun handleConflictUserException(e: UserConflictException): ResponseEntity<ApiResponse> =
        ResponseUtil.buildErrorResponse(HttpStatus.CONFLICT, "Nombre de usuario o email ya registrado")
}
