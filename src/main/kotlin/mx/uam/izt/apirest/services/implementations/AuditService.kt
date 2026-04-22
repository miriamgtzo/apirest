package mx.uam.izt.apirest.services.implementations

import mx.uam.izt.apirest.models.AuditLog
import mx.uam.izt.apirest.repositories.AuditLogRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.util.UUID

/**
 * Servicio de auditoría que registra eventos importantes del sistema.
 * Cada evento se guarda en dos lugares simultáneamente:
 * - Archivo audit.log para revisión rápida.
 * - Tabla audit_log en la base de datos para consultas y reportes.
 */


@Service
class AuditService(
     /** Repositorio inyectado para persistir los logs en la base de datos */
    val auditLogRepository: AuditLogRepository
) {
     /** Logger que escribe los eventos en el archivo audit.log */
    private val auditLogger = LoggerFactory.getLogger("AUDIT")


      /**
     * Registra un evento de inicio de sesión.
     * @param userId Identificador del usuario.
     * @param username Nombre del usuario.
     * @param success true si el login fue exitoso, false si fue fallido.
     */

    fun logLogin(userId: UUID, username: String, success: Boolean) {
        val status = if (success) "EXITOSO" else "FALLIDO"
        auditLogger.info("LOGIN $status | Usuario: $username | ID: $userId")

        auditLogRepository.save(
            AuditLog(
                eventType = "LOGIN_$status",
                username = username,
                userId = userId,
                success = success
            )
        )
    }

    /**
     * Registra un evento de cierre de sesión.
     * @param userId Identificador del usuario.
     * @param username Nombre del usuario.
     */

    fun logLogout(userId: UUID, username: String) {
        auditLogger.info("LOGOUT | Usuario: $username | ID: $userId")

        auditLogRepository.save(
            AuditLog(
                eventType = "LOGOUT",
                username = username,
                userId = userId,
                success = true
            )
        )
    }

    /**
     * Registra un evento de actualización de token de acceso.
     * @param userId Identificador del usuario.
     * @param username Nombre del usuario.
     */
    
    fun logTokenRefresh(userId: UUID, username: String) {
        auditLogger.info("TOKEN_REFRESH | Usuario: $username | ID: $userId")

        auditLogRepository.save(
            AuditLog(
                eventType = "TOKEN_REFRESH",
                username = username,
                userId = userId,
                success = true
            )
        )
    }
}