package mx.uam.izt.apirest.exceptions.auth

import mx.uam.izt.apirest.dtos.ApiResponse
import io.jsonwebtoken.ExpiredJwtException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class HandlerTokenException {

    @ExceptionHandler(ExpiredJwtException::class)
    fun handleExpiredTokenException(e: ExpiredJwtException): ResponseEntity<ApiResponse> {
        val response = ApiResponse(
            code = HttpStatus.UNAUTHORIZED.value(),
            message = "Token expirado",
            value = null
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response)
    }

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleIllegalArgumentException(e: IllegalArgumentException): ResponseEntity<ApiResponse> {
        val response = ApiResponse(
            code = HttpStatus.BAD_REQUEST.value(),
            message = "Token invalido",
            value = null
        )
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response)
    }

    @ExceptionHandler(ExpiredTokenException::class)
    fun handleExpiredTokenException(e: ExpiredTokenException): ResponseEntity<ApiResponse> {
        val response = ApiResponse(
            code = HttpStatus.UNAUTHORIZED.value(),
            message = "Token expirado",
            value = null
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response)
    }

    @ExceptionHandler(InvalidTokenException::class)
    fun handlerInvalidTokenException(e: InvalidTokenException): ResponseEntity<ApiResponse> {
        val response = ApiResponse(
            code = HttpStatus.UNAUTHORIZED.value(),
            message = "Token invalido",
            value = null
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response)
    }
}