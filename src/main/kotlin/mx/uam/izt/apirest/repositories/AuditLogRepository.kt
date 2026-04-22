package mx.uam.izt.apirest.repositories

import mx.uam.izt.apirest.models.AuditLog
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

/**
 * Repositorio para acceder a la tabla audit_log en la base de datos.
 * Extiende JpaRepository proporcionando métodos como save(), findAll() y findById()
 * sin necesidad de escribir queries SQL manualmente.
 */

interface AuditLogRepository : JpaRepository<AuditLog, UUID>