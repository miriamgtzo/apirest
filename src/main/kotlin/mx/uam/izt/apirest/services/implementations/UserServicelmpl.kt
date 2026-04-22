package mx.uam.izt.apirest.services.implementations

import mx.uam.izt.apirest.dtos.user.CreateUserDto
import mx.uam.izt.apirest.dtos.user.PasswordUserDto
import mx.uam.izt.apirest.dtos.user.ResponseUserDto
import mx.uam.izt.apirest.dtos.user.UpdateUserDto
import mx.uam.izt.apirest.dtos.user.UserDto
import mx.uam.izt.apirest.exceptions.user.UserConflictException
import mx.uam.izt.apirest.exceptions.user.UserInvalidDataException
import mx.uam.izt.apirest.exceptions.user.UserNotFoundException
import mx.uam.izt.apirest.models.User
import mx.uam.izt.apirest.repositories.user.UserRepository
import mx.uam.izt.apirest.repositories.user.UserSpecification
import mx.uam.izt.apirest.services.interfaces.UserService
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.UUID


@Service
class UserServiceImpl(
    private val userRepository: UserRepository,
) : UserService {

    override fun get(
        is_active: Boolean?,
        is_deleted: Boolean?,
        is_superuser: Boolean?,
        email_verified: Boolean?,
        pageable: Pageable,
    ): Page<UserDto> {
        val specs =
            UserSpecification
                .isActive(is_active)
                .and(UserSpecification.isDeleted(is_deleted))
                .and(UserSpecification.isSuperUser(is_superuser))
                .and(UserSpecification.hasEmailVerified(email_verified))

        val usersPage = userRepository.findAll(specs, pageable)

        if (usersPage.isEmpty) {
            throw RuntimeException("No se encontraron los usuarios")
        }

        val userDtos: List<UserDto> =
            usersPage.content.map { user ->
                UserDto(
                    id = user.id,
                    username = user.username,
                    email = user.email,
                    first_name = user.firstName,
                    last_name = user.lastName,
                    is_active = user.isActive,
                    is_superuser = user.isSuperUser,
                    date_joined = user.dateJoined,
                    created_at = user.createdAt,
                    modified_at = user.modifiedAt,
                    is_deleted = user.isDeleted,
                    deleted_at = user.deletedAt,
                    profile_picture = user.profilePicture,
                    email_verified = user.emailVerified,
                    email_verified_at = user.emailVerifiedAt,
                    nationality = user.nationality,
                    occupation = user.occupation,
                    date_of_birth = user.dateOfBirth,
                    contact_phone_number = user.contactPhoneNumber,
                    gender = user.gender,
                    address = user.address,
                    address_number = user.addressNumber,
                    address_interior_number = user.addressInteriorNumber,
                    address_complement = user.addressComplement,
                    address_neighborhood = user.addressNeighborhood,
                    address_zip_code = user.addressZipCode,
                    address_city = user.addressCity,
                    address_state = user.addressState,
                    role = user.role,
                )
            }

        return PageImpl(userDtos, pageable, usersPage.totalElements)
    }

    override fun get(id: UUID): UserDto {
        val user = userRepository.findById(id).orElseThrow { UserNotFoundException("Usuario no encontrado") }

        return UserDto(
            id = user.id,
            username = user.username,
            email = user.email,
            first_name = user.firstName,
            last_name = user.lastName,
            is_active = user.isActive,
            is_superuser = user.isSuperUser,
            date_joined = user.dateJoined,
            created_at = user.createdAt,
            modified_at = user.modifiedAt,
            is_deleted = user.isDeleted,
            deleted_at = user.deletedAt,
            profile_picture = user.profilePicture,
            email_verified = user.emailVerified,
            email_verified_at = user.emailVerifiedAt,
            nationality = user.nationality,
            occupation = user.occupation,
            date_of_birth = user.dateOfBirth,
            contact_phone_number = user.contactPhoneNumber,
            gender = user.gender,
            address = user.address,
            address_number = user.addressNumber,
            address_interior_number = user.addressInteriorNumber,
            address_complement = user.addressComplement,
            address_neighborhood = user.addressNeighborhood,
            address_zip_code = user.addressZipCode,
            address_city = user.addressCity,
            address_state = user.addressState,
            role = user.role,
        )
    }

    override fun create(createUserDto: CreateUserDto): ResponseUserDto {
        userRepository.findByUsername(createUserDto.username).ifPresent { throw UserConflictException() }

        createUserDto.email?.let { userRepository.findByEmail(it).ifPresent { throw UserConflictException() } }

        val now = LocalDateTime.now()

        val user = User(
            id = UUID.randomUUID(),
            password = createUserDto.password,
            username = createUserDto.username,
            firstName = createUserDto.first_name,
            lastName = createUserDto.last_name,
            email = createUserDto.email,
            profilePicture = createUserDto.profile_picture,
            nationality = createUserDto.nationality,
            occupation = createUserDto.occupation,
            dateOfBirth = createUserDto.date_of_birth,
            contactPhoneNumber = createUserDto.contact_phone_number,
            gender = createUserDto.gender,
            address = createUserDto.address,
            addressNumber = createUserDto.address_number,
            addressInteriorNumber = createUserDto.address_interior_number,
            addressComplement = createUserDto.address_complement,
            addressNeighborhood = createUserDto.address_neighborhood,
            addressZipCode = createUserDto.address_zip_code,
            addressCity = createUserDto.address_city,
            addressState = createUserDto.address_state,
            role = createUserDto.role,
            lastLogin = null,
            isSuperUser = createUserDto.is_superuser,
            isActive = createUserDto.is_active,
            dateJoined = now,
            createdAt = now,
            modifiedAt = now,
            isDeleted = false,
            deletedAt = null,
            emailVerified = false,
            emailVerifiedAt = null,
        )

        val userSaved = userRepository.save(user)

        return ResponseUserDto(
            id = userSaved.id,
            username = userSaved.username,
            email = userSaved.email,
            first_name = userSaved.firstName,
            last_name = userSaved.lastName,
            is_active = userSaved.isActive,
            role = userSaved.role,
        )
    }

    override fun fullUpdate(id: UUID, createUserDto: CreateUserDto): ResponseUserDto {
        userRepository.findByUsername(createUserDto.username).ifPresent { throw UserConflictException() }

        createUserDto.email?.let { userRepository.findByEmail(it).ifPresent { throw UserConflictException() } }

        val user = userRepository.findById(id).orElseThrow { UserNotFoundException() }

        user.username = createUserDto.username
        user.password = createUserDto.password
        user.email = createUserDto.email
        user.firstName = createUserDto.first_name
        user.lastName = createUserDto.last_name
        user.isActive = createUserDto.is_active
        user.isSuperUser = createUserDto.is_superuser
        user.profilePicture = createUserDto.profile_picture
        user.nationality = createUserDto.nationality
        user.occupation = createUserDto.occupation
        user.dateOfBirth = createUserDto.date_of_birth
        user.contactPhoneNumber = createUserDto.contact_phone_number
        user.gender = createUserDto.gender
        user.address = createUserDto.address
        user.addressNumber = createUserDto.address_number
        user.addressInteriorNumber = createUserDto.address_interior_number
        user.addressComplement = createUserDto.address_complement
        user.addressNeighborhood = createUserDto.address_neighborhood
        user.addressZipCode = createUserDto.address_zip_code
        user.addressCity = createUserDto.address_city
        user.addressState = createUserDto.address_state
        user.role = createUserDto.role

        val updatedUser = userRepository.save(user)

        return ResponseUserDto(
            id = updatedUser.id,
            username = updatedUser.username,
            email = updatedUser.email,
            first_name = updatedUser.firstName,
            last_name = updatedUser.lastName,
            is_active = updatedUser.isActive,
            role = updatedUser.role,
        )
    }

    override fun update(id: UUID, userUpdateDto: UpdateUserDto): ResponseUserDto {
        userUpdateDto.username?.let { userRepository.findByUsername(it).ifPresent { throw UserConflictException() } }

        userUpdateDto.email?.let { userRepository.findByEmail(it).ifPresent { throw UserConflictException() } }

        val user = userRepository.findById(id).orElseThrow { UserNotFoundException() }

        userUpdateDto.username?.let { user.username = it }
        userUpdateDto.password?.let { user.password = it }
        userUpdateDto.email?.let { user.email = it }
        userUpdateDto.first_name?.let { user.firstName = it }
        userUpdateDto.last_name?.let { user.lastName = it }
        userUpdateDto.is_active?.let { user.isActive = it }
        userUpdateDto.is_superuser?.let { user.isSuperUser = it }
        userUpdateDto.profile_picture?.let { user.profilePicture = it }
        userUpdateDto.nationality?.let { user.nationality = it }
        userUpdateDto.occupation?.let { user.occupation = it }
        userUpdateDto.date_of_birth?.let { user.dateOfBirth = it }
        userUpdateDto.contact_phone_number?.let { user.contactPhoneNumber = it }
        userUpdateDto.gender?.let { user.gender = it }
        userUpdateDto.address?.let { user.address = it }
        userUpdateDto.address_number?.let { user.addressNumber = it }
        userUpdateDto.address_interior_number?.let { user.addressInteriorNumber = it }
        userUpdateDto.address_complement?.let { user.addressComplement = it }
        userUpdateDto.address_neighborhood?.let { user.addressNeighborhood = it }
        userUpdateDto.address_zip_code?.let { user.addressZipCode = it }
        userUpdateDto.address_city?.let { user.addressCity = it }
        userUpdateDto.address_state?.let { user.addressState = it }
        userUpdateDto.role?.let { user.role = it }

        val updatedUser = userRepository.save(user)

        return ResponseUserDto(
            id = updatedUser.id,
            username = updatedUser.username,
            email = updatedUser.email,
            first_name = updatedUser.firstName,
            last_name = updatedUser.lastName,
            is_active = updatedUser.isActive,
            role = updatedUser.role,
        )
    }

    override fun delete(id: UUID): Map<String, Any?> {
        val user = userRepository.findById(id).orElseThrow { UserNotFoundException() }

        if (user.isDeleted) {
            throw UserInvalidDataException("Usuario ya eliminado")
        }

        val now = LocalDateTime.now()
        user.isDeleted = true
        user.deletedAt = now

        val updatedUser = userRepository.save(user)
        return mapOf(
            "id" to updatedUser.id,
            "is_deleted" to updatedUser.isDeleted,
            "deleted_at" to updatedUser.deletedAt?.toString(),
        )
    }

    override fun restore(id: UUID): Map<String, Any?> {
        val user = userRepository.findById(id).orElseThrow { UserNotFoundException() }

        if (!user.isDeleted) {
            throw UserInvalidDataException("El usuario no estaba eliminado")
        }

        user.isDeleted = false
        user.deletedAt = null

        val updatedUser = userRepository.save(user)
        return mapOf(
            "id" to updatedUser.id,
            "is_deleted" to updatedUser.isDeleted,
            "deleted_at" to updatedUser.deletedAt?.toString(),
        )
    }

    override fun verifyEmail(id: UUID): Map<String, Any> {
        val user = userRepository.findById(id).orElseThrow { UserNotFoundException() }

        if (user.email == null) {
            throw UserInvalidDataException("No existe el email")
        }

        if (user.emailVerified) {
            throw UserInvalidDataException("El email ya estaba verificado")
        }

        val now = LocalDateTime.now()
        user.emailVerified = true
        user.emailVerifiedAt = now

        val updatedUser = userRepository.save(user)
        return mapOf(
            "id" to updatedUser.id,
            "email" to updatedUser.email.toString(),
            "email_verified" to updatedUser.emailVerified,
            "email_verified_at" to updatedUser.emailVerifiedAt.toString(),
        )
    }

    override fun activate(id: UUID): Map<String, Any> {
        val user = userRepository.findById(id).orElseThrow { UserNotFoundException() }

        if (user.isActive) {
            throw UserInvalidDataException("El usuario ya estaba activo")
        }

        user.isActive = true
        val updatedUser = userRepository.save(user)

        return mapOf(
            "id" to updatedUser.id,
            "username" to updatedUser.username,
            "is_active" to updatedUser.isActive,
        )
    }

    override fun deactivate(id: UUID): Map<String, Any> {
        val user = userRepository.findById(id).orElseThrow { UserNotFoundException() }

        if (!user.isActive) {
            throw UserInvalidDataException("El usuario ya estaba desactivado")
        }

        user.isActive = false
        val updatedUser = userRepository.save(user)

        return mapOf(
            "id" to updatedUser.id,
            "username" to updatedUser.username,
            "is_active" to updatedUser.isActive,
        )
    }

    override fun changePassword(id: UUID, changePasswordDto: PasswordUserDto): Boolean {
        if (changePasswordDto.new_password != changePasswordDto.confirm_password) {
            throw UserInvalidDataException("Las contraseñas no coinciden")
        }

        val user = userRepository.findById(id).orElseThrow { UserNotFoundException() }

        if (user.password != changePasswordDto.current_password) {
            throw UserInvalidDataException("La contraseña actual no coincide")
        }

        user.password = changePasswordDto.new_password
        userRepository.save(user)

        return true
    }

    override fun resetPassword(email: String): Boolean {
        val user = userRepository.findByEmail(email).orElseThrow { UserNotFoundException() }

        if (!user.emailVerified) {
            throw UserInvalidDataException("El email no está verificado")
        }

        // Aquí se puede agregar lógica para enviar un correo con el token de restablecimiento

        return true
    }
}