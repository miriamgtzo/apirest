package mx.uam.izt.apirest.controllers

import mx.uam.izt.apirest.dtos.ApiResponse
import mx.uam.izt.apirest.dtos.user.CreateUserDto
import mx.uam.izt.apirest.dtos.user.EmailUserDto
import mx.uam.izt.apirest.dtos.user.PasswordUserDto
import mx.uam.izt.apirest.dtos.user.UpdateUserDto
import mx.uam.izt.apirest.services.implementations.UserServiceImpl
import mx.uam.izt.apirest.utils.ResponseUtil
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import jakarta.validation.Valid
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.web.PageableDefault
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/api/users")
class UsersController(
    private val userServiceImpl: UserServiceImpl,
) {

    @Operation(summary = "Obtiene una lista paginada de usuarios")
    @GetMapping
    fun getUsers(
        @RequestParam(required = false) is_active: Boolean? = null,
        @RequestParam(required = false) is_deleted: Boolean? = null,
        @RequestParam(required = false) is_superuser: Boolean? = null,
        @RequestParam(required = false) email_verified: Boolean? = null,
        @Parameter(hidden = true) @ParameterObject @PageableDefault(size = 10, sort = ["id"], direction = Sort.Direction.ASC) pageable: Pageable,
    ): ResponseEntity<ApiResponse> {
        val users = userServiceImpl.get(is_active, is_deleted, is_superuser, email_verified, pageable)
        val message = "Usuarios obtenidos exitosamente"
        return ResponseUtil.buildSuccessResponse(message, users)
    }

    @Operation(summary = "Obtiene un usuario por su id")
    @GetMapping("/{id}")
    fun getUserById(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val user = userServiceImpl.get(id)
        val message = "Usuario encontrado"
        return ResponseUtil.buildSuccessResponse(message, user)
    }

    @Operation(summary = "Crea un nuevo usuario")
    @PostMapping
    fun createUser(
        @Valid @RequestBody createUserDto: CreateUserDto,
    ): ResponseEntity<ApiResponse> {
        val user = userServiceImpl.create(createUserDto)
        val message = "Usuario creado exitosamente"
        return ResponseUtil.buildCreatedResponse(message, user)
    }

    @Operation(summary = "Actualiza completamente un usuario")
    @PutMapping("/{id}")
    fun fullUpdateUser(
        @PathVariable id: UUID,
        @Valid @RequestBody updates: CreateUserDto,
    ): ResponseEntity<ApiResponse> {
        val updatedUser = userServiceImpl.fullUpdate(id, updates)
        val message = "Usuario actualizado exitosamente"
        return ResponseUtil.buildCreatedResponse(message, updatedUser)
    }

    @Operation(summary = "Actualiza parcialmente un usuario")
    @PatchMapping("/{id}")
    fun updateUser(
        @PathVariable id: UUID,
        @RequestBody updates: UpdateUserDto,
    ): ResponseEntity<ApiResponse> {
        val updatedUser = userServiceImpl.update(id, updates)
        val message = "Usuario actualizado exitosamente"
        return ResponseUtil.buildCreatedResponse(message, updatedUser)
    }

    @Operation(summary = "Elimina lógicamente un usuario")
    @DeleteMapping("/{id}")
    fun logicallyDeleteUser(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val deletedUser = userServiceImpl.delete(id)
        val message = "Usuario eliminado exitosamente"
        return ResponseUtil.buildSuccessResponse(message, deletedUser)
    }

    @Operation(summary = "Restaura un usuario eliminado lógicamente")
    @PatchMapping("/{id}/restore")
    fun restoreDeleteUser(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val userRestored = userServiceImpl.restore(id)
        val message = "Usuario restaurado exitosamente"
        return ResponseUtil.buildSuccessResponse(message, userRestored)
    }

    @Operation(summary = "Verifica el correo electrónico de un usuario")
    @PostMapping("/{id}/verify-email")
    fun verifyEmailUser(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val userEmailVerified = userServiceImpl.verifyEmail(id)
        val message = "Email verificado exitosamente"
        return ResponseUtil.buildSuccessResponse(message, userEmailVerified)
    }

    @Operation(summary = "Activa un usuario desactivado")
    @PatchMapping("/{id}/activate")
    fun activateUser(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val activatedUser = userServiceImpl.activate(id)
        val message = "Usuario activado exitosamente"
        return ResponseUtil.buildSuccessResponse(message, activatedUser)
    }

    @Operation(summary = "Desactiva un usuario activado")
    @PatchMapping("/{id}/deactivate")
    fun deactivateUser(
        @PathVariable id: UUID,
    ): ResponseEntity<ApiResponse> {
        val deactivatedUser = userServiceImpl.deactivate(id)
        val message = "Usuario desactivado exitosamente"
        return ResponseUtil.buildSuccessResponse(message, deactivatedUser)
    }

    @Operation(summary = "Cambia la contraseña de un usuario")
    @PostMapping("/{id}/change-password")
    fun changeUserPassword(
        @PathVariable id: UUID,
        @Valid @RequestBody body: PasswordUserDto,
    ): ResponseEntity<ApiResponse> {
        val result = userServiceImpl.changePassword(id, body)
        val message = "Contraseña cambiada exitosamente"
        return ResponseUtil.buildSuccessResponse(message, result)
    }

    @Operation(summary = "Solicita el restablecimiento de la contraseña de un usuario")
    @PostMapping("/request-password-reset")
    fun resetUserPassword(
        @Valid @RequestBody request: EmailUserDto,
    ): ResponseEntity<ApiResponse> {
        val result = userServiceImpl.resetPassword(request.email)
        val message = "Solicitud de restablecimiento exitosa"
        return ResponseUtil.buildSuccessResponse(message, result)
    }
}