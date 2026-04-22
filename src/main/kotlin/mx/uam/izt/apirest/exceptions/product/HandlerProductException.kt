package mx.uam.izt.apirest.exceptions.product

import mx.uam.izt.apirest.dtos.ApiResponse
import mx.uam.izt.apirest.utils.ResponseUtil
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class HandlerProductException {

    @ExceptionHandler(ProductInvalidDataException::class)
    fun handleProductInvalidDataException(e: ProductInvalidDataException): ResponseEntity<ApiResponse> =
        ResponseUtil.buildErrorResponse(HttpStatus.BAD_REQUEST, e.message ?: "Datos inválidos")

    @ExceptionHandler(ProductNotFoundException::class)
    fun handleProductNotFoundException(e: ProductNotFoundException): ResponseEntity<ApiResponse> =
        ResponseUtil.buildErrorResponse(HttpStatus.NOT_FOUND, e.message ?: "Producto no encontrado")
}