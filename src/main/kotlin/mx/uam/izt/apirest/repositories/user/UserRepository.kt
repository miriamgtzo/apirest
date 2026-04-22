package mx.uam.izt.apirest.repositories.user

import mx.uam.izt.apirest.models.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.stereotype.Repository
import java.util.Optional
import java.util.UUID

interface UserRepository :
    JpaRepository<User, UUID>,
    JpaSpecificationExecutor<User> {

    fun findByUsername(username: String): Optional<User>

    fun findByEmail(email: String): Optional<User>
}