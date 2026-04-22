package mx.uam.izt.apirest.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.UrlBasedCorsConfigurationSource
import org.springframework.web.filter.CorsFilter

@Configuration
class CorsConfig {

    // Lee los orígenes desde application.properties
    @Value("\${cors.allowed-origins}")
    lateinit var allowedOrigins: String

    @Bean
    fun corsFilter(): CorsFilter {
        val source = UrlBasedCorsConfigurationSource()
        val config = CorsConfiguration()

        // Permite envío de credenciales (tokens JWT, cookies)
        config.allowCredentials = true

        // Registra cada origen definido en properties
        allowedOrigins.split(",").forEach { origin ->
            config.addAllowedOrigin(origin.trim())
        }

        // Permite todos los headers y métodos HTTP
        config.addAllowedHeader("*")
        config.addAllowedMethod("*")

        // Aplica la config a todas las rutas
        source.registerCorsConfiguration("/**", config)

        return CorsFilter(source)
    }
}