package mx.uam.izt.apirest.services.implementations

import mx.uam.izt.apirest.services.implementations.AuditService
import mx.uam.izt.apirest.models.AuditLog
import mx.uam.izt.apirest.repositories.AuditLogRepository
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.argumentCaptor
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import java.util.UUID
import kotlin.test.assertEquals

@ExtendWith(MockitoExtension::class)
class AuditServiceTest {

    @Mock
    lateinit var auditLogRepository: AuditLogRepository

    @InjectMocks
    lateinit var auditService: AuditService

    private val fakeUserId = UUID.randomUUID()
    private val fakeUsername = "testuser"

    // ─────────────────────────────────────────────
    // PRUEBAS PARA logLogin
    // ─────────────────────────────────────────────

    @Test
    fun `logLogin exitoso llama a save una vez`() {
        auditService.logLogin(fakeUserId, fakeUsername, true)
        verify(auditLogRepository, times(1)).save(any())
    }

    @Test
    fun `logLogin exitoso guarda eventType LOGIN_EXITOSO`() {
        auditService.logLogin(fakeUserId, fakeUsername, true)

        val captor = argumentCaptor<AuditLog>()
        verify(auditLogRepository).save(captor.capture())

        assertEquals("LOGIN_EXITOSO", captor.firstValue.eventType)
        assertEquals(fakeUsername, captor.firstValue.username)
        assertEquals(fakeUserId, captor.firstValue.userId)
        assertEquals(true, captor.firstValue.success)
    }

    @Test
    fun `logLogin fallido guarda eventType LOGIN_FALLIDO`() {
        auditService.logLogin(fakeUserId, fakeUsername, false)

        val captor = argumentCaptor<AuditLog>()
        verify(auditLogRepository).save(captor.capture())

        assertEquals("LOGIN_FALLIDO", captor.firstValue.eventType)
        assertEquals(false, captor.firstValue.success)
    }

    // ─────────────────────────────────────────────
    // PRUEBAS PARA logLogout
    // ─────────────────────────────────────────────

    @Test
    fun `logLogout llama a save una vez`() {
        auditService.logLogout(fakeUserId, fakeUsername)
        verify(auditLogRepository, times(1)).save(any())
    }

    @Test
    fun `logLogout guarda eventType LOGOUT con success true`() {
        auditService.logLogout(fakeUserId, fakeUsername)

        val captor = argumentCaptor<AuditLog>()
        verify(auditLogRepository).save(captor.capture())

        assertEquals("LOGOUT", captor.firstValue.eventType)
        assertEquals(fakeUsername, captor.firstValue.username)
        assertEquals(fakeUserId, captor.firstValue.userId)
        assertEquals(true, captor.firstValue.success)
    }

    // ─────────────────────────────────────────────
    // PRUEBAS PARA logTokenRefresh
    // ─────────────────────────────────────────────

    @Test
    fun `logTokenRefresh llama a save una vez`() {
        auditService.logTokenRefresh(fakeUserId, fakeUsername)
        verify(auditLogRepository, times(1)).save(any())
    }

    @Test
    fun `logTokenRefresh guarda eventType TOKEN_REFRESH con success true`() {
        auditService.logTokenRefresh(fakeUserId, fakeUsername)

        val captor = argumentCaptor<AuditLog>()
        verify(auditLogRepository).save(captor.capture())

        assertEquals("TOKEN_REFRESH", captor.firstValue.eventType)
        assertEquals(fakeUsername, captor.firstValue.username)
        assertEquals(fakeUserId, captor.firstValue.userId)
        assertEquals(true, captor.firstValue.success)
    }
}