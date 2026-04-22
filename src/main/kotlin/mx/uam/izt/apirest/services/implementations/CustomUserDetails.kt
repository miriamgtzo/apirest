package mx.uam.izt.apirest.services.implementations

import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.userdetails.UserDetails
import java.util.UUID

class CustomUserDetails(
    private val id: UUID,
    private val username: String,
    private val password: String,
    private val authorities: Collection<GrantedAuthority> = emptyList()
) : UserDetails {

    fun getId(): UUID = id

    override fun getAuthorities(): Collection<GrantedAuthority> = authorities

    override fun getPassword(): String = password

    override fun getUsername(): String = username
}