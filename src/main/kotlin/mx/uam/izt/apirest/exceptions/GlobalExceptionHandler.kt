package mx.uam.izt.apirest.exceptions

import mx.uam.izt.apirest.dtos.ApiResponse
import mx.uam.izt.apirest.utils.ResponseUtil
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice


@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException::class)
    fun handleRuntimeException(e: RuntimeException): ResponseEntity<ApiResponse> =
        ResponseUtil.buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, e.message ?: "Error interno del servidor")
}
