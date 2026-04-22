package mx.uam.izt.apirest.models

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.UUID
   
/**
 * Entidad que representa un registro de auditoría en la base de datos.
 * Hibernate crea automáticamente la tabla audit_log a partir de esta clase.
 */

@Entity
@Table(name = "audit_log")
data class AuditLog(
    @Id
    @Column(name = "id", columnDefinition = "uuid", updatable = false, nullable = false)
    val id: UUID = UUID.randomUUID(),

    @Column(name = "event_type", nullable = false)
    val eventType: String,

    @Column(name = "username", nullable = false)
    val username: String,

    @Column(name = "user_id", nullable = false)
    val userId: UUID,

    @Column(name = "success", nullable = false)
    val success: Boolean,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now()
)