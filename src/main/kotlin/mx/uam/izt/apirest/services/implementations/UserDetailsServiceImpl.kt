package mx.uam.izt.apirest.services.implementations

import mx.uam.izt.apirest.exceptions.user.UserNotFoundException
import mx.uam.izt.apirest.repositories.user.UserRepository
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.stereotype.Service

@Service
class UserDetailsServiceImpl(
    private val userRepository: UserRepository,
) : UserDetailsService {

    override fun loadUserByUsername(username: String): CustomUserDetails {
        val user = userRepository.findByUsername(username)
            .orElseThrow { throw BadCredentialsException("Usuarios y/o contraseña incorrecto") }

        val authorities: Collection<GrantedAuthority> = user.role
            ?.let { listOf(SimpleGrantedAuthority(it)) }
            ?: emptyList()

        return CustomUserDetails(
            id = user.id,
            username = user.username,
            password = user.password,
            authorities = authorities
        )
    }
}