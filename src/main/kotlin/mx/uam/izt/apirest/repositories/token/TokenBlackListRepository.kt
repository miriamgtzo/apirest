package mx.uam.izt.apirest.repositories.token

import mx.uam.izt.apirest.models.TokenBlackList
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional
import java.util.UUID

interface TokenBlackListRepository : JpaRepository<TokenBlackList, UUID> {
    fun findByJti(jti: String): Optional<TokenBlackList>
}