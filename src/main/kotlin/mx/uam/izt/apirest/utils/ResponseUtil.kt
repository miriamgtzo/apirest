package mx.uam.izt.apirest.utils

import mx.uam.izt.apirest.dtos.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity

object ResponseUtil {

    fun buildSuccessResponse(message: String, value: Any): ResponseEntity<ApiResponse> {
        val response = ApiResponse(
            code = HttpStatus.OK.value(),
            message = message,
            value = value
        )
        return ResponseEntity.ok(response)
    }

    fun buildCreatedResponse(message: String, value: Any): ResponseEntity<ApiResponse> {
        val response = ApiResponse(
            code = HttpStatus.CREATED.value(),
            message = message,
            value = value
        )
        return ResponseEntity(response, HttpStatus.CREATED)
    }

    fun buildErrorResponse(status: HttpStatus, message: String): ResponseEntity<ApiResponse> {
        val response = ApiResponse(
            code = status.value(),
            message = message,
            value = null
        )
        return ResponseEntity(response, status)
    }
}