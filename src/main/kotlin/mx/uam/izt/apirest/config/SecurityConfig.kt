package mx.uam.izt.apirest.config

import mx.uam.izt.apirest.services.implementations.UserDetailsServiceImpl
import mx.uam.izt.apirest.utils.JwtUtil
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.DelegatingPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter

@Configuration
@EnableWebSecurity
class SecurityConfig(
    val jwtUtil: JwtUtil,
    val userDetailsServiceImpl: UserDetailsServiceImpl,
) {
    @Bean
    fun authenticationManager(
        http: HttpSecurity,
        passwordEncoder: PasswordEncoder,
        userDetailsServiceImpl: UserDetailsServiceImpl,
    ): AuthenticationManager {
        val builder = http.getSharedObject(AuthenticationManagerBuilder::class.java)
        builder
            .userDetailsService(userDetailsServiceImpl)
            .passwordEncoder(passwordEncoder)
        return builder.build()
    }

    @Bean
    fun passwordEncoder(): PasswordEncoder {
        val encoders = mutableMapOf<String, PasswordEncoder>()

        encoders["noop"] = PlainTextPasswordEncoder()

        encoders["bcrypt"] = BCryptPasswordEncoder()

        return DelegatingPasswordEncoder("bcrypt", encoders)
    }

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain =
        http
            .cors { } 
            .csrf { it.disable() }
            .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
            .authorizeHttpRequests {
                it
                  .requestMatchers("/api/auth/*", "/", "/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**")
                    //.requestMatchers("/api/auth/**", "/", "/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
                    .permitAll()
                    .anyRequest()
                    .authenticated()
            }.addFilterBefore(
                JwtAuthFilter(jwtUtil, userDetailsServiceImpl),
                UsernamePasswordAuthenticationFilter::class.java,
            ).build()
    }
