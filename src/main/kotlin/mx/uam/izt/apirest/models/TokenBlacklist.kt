package mx.uam.izt.apirest.models

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "token_blacklist")
data class TokenBlackList(
    @Id
    @Column(name = "id", columnDefinition = "uuid", updatable = false, nullable = false)
    val id: UUID,
    @Column(name = "jti", nullable = false)
    val jti: String,
    @Column(name = "user_id", nullable = false)
    val userId: UUID,
    @Column(name = "revoked_at", nullable = false)
    val revokedAt: LocalDateTime,
    @Column(name = "expires_at", nullable = false)
    val expiresAt: LocalDateTime,
    @Column(name = "motivo", nullable = true)
    val motivo: String,
)