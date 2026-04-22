package mx.uam.izt.apirest.services.interfaces

import mx.uam.izt.apirest.dtos.user.CreateUserDto
import mx.uam.izt.apirest.dtos.user.PasswordUserDto
import mx.uam.izt.apirest.dtos.user.ResponseUserDto
import mx.uam.izt.apirest.dtos.user.UpdateUserDto
import mx.uam.izt.apirest.dtos.user.UserDto
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import java.util.UUID

interface UserService {

    fun get(
        is_active: Boolean?,
        is_deleted: Boolean?,
        is_superuser: Boolean?,
        email_verified: Boolean?,
        pageable: Pageable,
    ): Page<UserDto>

    fun get(id: UUID): UserDto

    fun create(createUserDto: CreateUserDto): ResponseUserDto

    fun fullUpdate(
        id: UUID,
        createUserDto: CreateUserDto,
    ): ResponseUserDto

    fun update(
        id: UUID,
        userUpdateDto: UpdateUserDto,
    ): ResponseUserDto

    fun delete(id: UUID): Map<String, Any?>

    fun restore(id: UUID): Map<String, Any?>

    fun verifyEmail(id: UUID): Map<String, Any>

    fun activate(id: UUID): Map<String, Any>

    fun deactivate(id: UUID): Map<String, Any>

    fun changePassword(
        id: UUID,
        changePasswordDto: PasswordUserDto,
    ): Boolean

    fun resetPassword(email: String): Boolean
}