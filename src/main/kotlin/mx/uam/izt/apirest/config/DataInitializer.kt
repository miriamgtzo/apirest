package mx.uam.izt.apirest.config

import mx.uam.izt.apirest.models.User
import mx.uam.izt.apirest.repositories.user.UserRepository
import org.slf4j.LoggerFactory
import org.springframework.boot.CommandLineRunner
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

/**
 * Esta clase crea un usuario para poder acceder al api y obtener tokens
 * y hacer funcionar el api.
 */
@Component
class DataInitializer(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) : CommandLineRunner {

    private val log = LoggerFactory.getLogger(DataInitializer::class.java)

    override fun run(vararg args: String?) {
        registraUsuario()
    }

    fun registraUsuario() {
        val existeUsuario = userRepository.findByUsername("admin")

        if (existeUsuario.isEmpty) {
            log.info("Creando Usuario")

            val admin = User(
                id = UUID.randomUUID(),
                password = passwordEncoder.encode("AdmApiSpringBootKotlin"),
                lastLogin = null,
                isSuperUser = true,
                firstName = "Administrador",
                lastName = "Del Sistema",
                isActive = true,
                dateJoined = LocalDateTime.now(),
                createdAt = LocalDateTime.now(),
                modifiedAt = LocalDateTime.now(),
                isDeleted = false,
                deletedAt = null,
                username = "admin",
                email = "admin@prueba.com",
                profilePicture = null,
                emailVerified = true,
                emailVerifiedAt = LocalDateTime.now(),
                nationality = "Mexicana",
                occupation = "Administrador del Sistema",
                dateOfBirth = LocalDate.of(1990, 1, 1),
                contactPhoneNumber = "+525512345678",
                gender = "Femenino",
                address = "Calle Principal",
                addressNumber = "123",
                addressInteriorNumber = null,
                addressComplement = null,
                addressNeighborhood = "Centro",
                addressZipCode = "01000",
                addressCity = "Ciudad de México",
                addressState = "Ciudad de México",
                role = "ADMIN"
            )

            userRepository.save(admin)
            log.info("Usuario administrador creado exitosamente")
        } else {
            log.info("Usuario administrador ya existe")
        }
    }
}