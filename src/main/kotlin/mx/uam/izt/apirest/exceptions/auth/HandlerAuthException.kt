package mx.uam.izt.apirest.exceptions.auth

import mx.uam.izt.apirest.dtos.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.authentication.InternalAuthenticationServiceException
import org.springframework.security.core.AuthenticationException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class HandlerAuthException {
    
    @ExceptionHandler(AuthenticationException::class)
    fun handleAuthenticationException(e: AuthenticationException): ResponseEntity<ApiResponse> {
        val response = ApiResponse(
            code = HttpStatus.UNAUTHORIZED.value(),
            message = "Usuario y/o contraseña incorrecto",
            value = null
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response)
    }

    @ExceptionHandler(BadCredentialsException::class)
    fun handleBadCredentialsException(e: BadCredentialsException): ResponseEntity<ApiResponse> {
        val response = ApiResponse(
            code = HttpStatus.UNAUTHORIZED.value(),
            message = "Usuario y/o contraseña incorrecto",
            value = null
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response)
    }

    @ExceptionHandler(InternalAuthenticationServiceException::class)
    fun handleInternalAuthenticationServiceException(e: InternalAuthenticationServiceException): ResponseEntity<ApiResponse> {
        val response = ApiResponse(
            code = HttpStatus.UNAUTHORIZED.value(),
            message = "Usuario y/o contraseña incorrecto",
            value = null
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response)
    }
}