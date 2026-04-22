package mx.uam.izt.apirest.config

import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component

@Component
class PlainTextPasswordEncoder : PasswordEncoder {

    override fun encode(rawPassword: CharSequence): String = rawPassword.toString()

    override fun matches(rawPassword: CharSequence, encodedPassword: String): Boolean =
        rawPassword.toString() == encodedPassword
}