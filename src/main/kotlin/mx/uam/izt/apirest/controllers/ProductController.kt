package mx.uam.izt.apirest.controllers

import mx.uam.izt.apirest.dtos.ApiResponse
import mx.uam.izt.apirest.dtos.product.CreateProductDto
import mx.uam.izt.apirest.dtos.product.ImageProductDto
import mx.uam.izt.apirest.dtos.product.UpdateProductDto
import mx.uam.izt.apirest.services.implementations.ProductServiceImpl
import mx.uam.izt.apirest.utils.ResponseUtil
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import jakarta.validation.Valid
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.web.PageableDefault
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/products")
class ProductsController(
    private val productServiceImpl: ProductServiceImpl,
) {

    @Operation(summary = "Obtiene productos")
    @GetMapping(params = ["!min_price", "!max_price"])
    fun getProducts(
        @RequestParam(required = false) type: String? = null,
        @RequestParam(required = false) status: Boolean? = null,
        @RequestParam(required = false) is_deleted: Boolean? = null,
        @Parameter(hidden = true) @ParameterObject @PageableDefault(size = 10, sort = ["id"], direction = Sort.Direction.ASC) pageable: Pageable,
    ): ResponseEntity<ApiResponse> {
        val products = productServiceImpl.get(type, status, is_deleted, pageable)
        return ResponseUtil.buildSuccessResponse("Productos obtenidos exitosamente", products)
    }

    @Operation(summary = "Obtiene un producto por su id")
    @GetMapping("/{id}")
    fun getProduct(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val product = productServiceImpl.get(id)
        return ResponseUtil.buildSuccessResponse("Producto encontrado", product)
    }

    @Operation(summary = "Crea un nuevo producto")
    @PostMapping
    fun createProduct(
        @Valid @RequestBody createProductDto: CreateProductDto,
    ): ResponseEntity<ApiResponse> {
        val product = productServiceImpl.create(createProductDto)
        return ResponseUtil.buildCreatedResponse("Producto creado exitosamente", product)
    }

    @Operation(summary = "Actualiza completamente un producto por su id")
    @PutMapping("/{id}")
    fun fullUptadeProduct(
        @PathVariable id: UUID,
        @Valid @RequestBody createProductDto: CreateProductDto,
    ): ResponseEntity<ApiResponse> {
        val product = productServiceImpl.fullUpdate(id, createProductDto)
        return ResponseUtil.buildSuccessResponse("Producto actualizado exitosamente", product)
    }

    @Operation(summary = "Actualiza parcialmente un producto por su id")
    @PatchMapping("/{id}")
    fun updateProduct(
        @PathVariable id: UUID,
        @RequestBody productUpdateDto: UpdateProductDto,
    ): ResponseEntity<ApiResponse> {
        val product = productServiceImpl.update(id, productUpdateDto)
        return ResponseUtil.buildSuccessResponse("Producto actualizado exitosamente", product)
    }

    @Operation(summary = "Elimina lógicamente un producto por su id")
    @DeleteMapping("/{id}")
    fun deleteProduct(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val product = productServiceImpl.delete(id)
        return ResponseUtil.buildSuccessResponse("Producto eliminado exitosamente", product)
    }

    @Operation(summary = "Restaura un producto por su id")
    @PatchMapping("/{id}/restore")
    fun restoreProduct(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val product = productServiceImpl.restore(id)
        return ResponseUtil.buildSuccessResponse("Producto restaurado exitosamente", product)
    }

    @Operation(summary = "Busca coincidencias de productos por su nombre o descripción")
    @GetMapping("/search")
    fun searchProduct(
        @RequestParam(required = true) q: String? = null,
        @RequestParam(required = false) type: String?,
        @RequestParam(required = false) status: Boolean?,
        @RequestParam(required = false) is_deleted: Boolean?,
        @Parameter(hidden = true) @ParameterObject @PageableDefault(size = 10, sort = ["id"], direction = Sort.Direction.ASC) pageable: Pageable,
    ): ResponseEntity<ApiResponse> {
        val products = productServiceImpl.search(q, type, status, is_deleted, pageable)
        return ResponseUtil.buildSuccessResponse("Productos encontrados exitosamente", products)
    }

    @Operation(summary = "Obtiene productos por rango de precio")
    @GetMapping(params = ["min_price", "max_price"])
    fun getProductsByRangeOfPrice(
        @RequestParam(required = false) min_price: Float,
        @RequestParam(required = false) max_price: Float,
        @RequestParam(required = false) type: String,
        @RequestParam(required = false) status: Boolean,
        @RequestParam(required = false) is_deleted: Boolean,
        @Parameter(hidden = true) @ParameterObject @PageableDefault(size = 10, sort = ["id"], direction = Sort.Direction.ASC) pageable: Pageable,
    ): ResponseEntity<ApiResponse> {
        val products = productServiceImpl.getByRangeOfPrice(min_price, max_price, type, status, is_deleted, pageable)
        return ResponseUtil.buildSuccessResponse("Productos obtenidos exitosamente", products)
    }

    @Operation(summary = "Actualiza la imagen (URL) de un producto por su id")
    @PatchMapping("/{id}/update-image")
    fun updateImageOfProduct(
        @PathVariable id: UUID,
        @RequestBody body: ImageProductDto,
    ): ResponseEntity<ApiResponse> {
        val product = productServiceImpl.updateImage(id, body)
        return ResponseUtil.buildSuccessResponse("Imagen actualizada exitosamente", product)
    }

    @Operation(summary = "Desactiva un producto por su id")
    @PatchMapping("/{id}/deactivate")
    fun deactivateProduct(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val product = productServiceImpl.deactivate(id)
        return ResponseUtil.buildSuccessResponse("Producto desactivado exitosamente", product)
    }

    @Operation(summary = "Activa un producto por su id")
    @PatchMapping("/{id}/activate")
    fun activateProduct(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val product = productServiceImpl.activate(id)
        return ResponseUtil.buildSuccessResponse("Producto activado exitosamente", product)
    }
}