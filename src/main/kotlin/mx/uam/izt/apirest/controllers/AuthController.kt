package mx.uam.izt.apirest.controllers

import mx.uam.izt.apirest.dtos.ApiResponse
import mx.uam.izt.apirest.dtos.LoginRequest
import mx.uam.izt.apirest.dtos.TokenRequest
import mx.uam.izt.apirest.exceptions.auth.ExpiredTokenException
import mx.uam.izt.apirest.exceptions.auth.InvalidTokenException
import mx.uam.izt.apirest.services.implementations.CustomUserDetails
import mx.uam.izt.apirest.services.implementations.TokenBlackListServiceImpl
import mx.uam.izt.apirest.services.implementations.UserDetailsServiceImpl
import mx.uam.izt.apirest.utils.JwtUtil
import mx.uam.izt.apirest.utils.ResponseUtil
import io.swagger.v3.oas.annotations.Operation
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

import java.util.UUID
import org.slf4j.LoggerFactory
import mx.uam.izt.apirest.services.implementations.AuditService


@RestController
@RequestMapping("/api/auth")
class AuthController(
    val authManager: AuthenticationManager,
    val jwtUtil: JwtUtil,
    val userDetailsServiceImpl: UserDetailsServiceImpl,
    val tokenBlackListServiceImpl: TokenBlackListServiceImpl,
    val auditService: AuditService
) {

     private val logger = LoggerFactory.getLogger(AuthController::class.java)

    @Operation(summary = "Devuelve un token de acceso y un token de actualización")
    @PostMapping("/login")
    fun login(@RequestBody body: LoginRequest): ResponseEntity<ApiResponse> {
        val authRequest = UsernamePasswordAuthenticationToken(body.username, body.password)
        authManager.authenticate(authRequest)
        val userDetails = userDetailsServiceImpl.loadUserByUsername(body.username)
        val tokens = jwtUtil.createTokens(userDetails)

        return ResponseUtil.buildSuccessResponse(
            message = "Tokens generados exitosamente",
            value = tokens
        )
    }

    @Operation(summary = "Devuelve un nuevo token de acceso")
    @PostMapping("/refresh")
    fun refresh(@RequestBody refreshTokenRequest: TokenRequest): ResponseEntity<ApiResponse> {
        if(!jwtUtil.isRefreshToken(refreshTokenRequest.token)) {
            throw InvalidTokenException()
        }

        if(!tokenBlackListServiceImpl.isATokenValid(refreshTokenRequest)) {
            throw ExpiredTokenException()
        }

        val username = jwtUtil.extractUsername(refreshTokenRequest.token)
        if(username == null || username.isBlank()) {
            throw InvalidTokenException()
        }

        val userDetails = userDetailsServiceImpl.loadUserByUsername(username)
        val accessToken = jwtUtil.updateAccessToken(userDetails)

        return ResponseUtil.buildSuccessResponse(
            message = "Token generado exitosamente",
            value = accessToken
        )
    }

    @Operation(summary = "Devuelve la información del token de acceso")
    @PostMapping("/me")
    fun me(@RequestBody accessToken: TokenRequest): ResponseEntity<ApiResponse> {

        if (!jwtUtil.isAccessToken(accessToken.token)) {
            throw InvalidTokenException()
        }

        val info = jwtUtil.getInfo(accessToken.token)

        return ResponseUtil.buildSuccessResponse(
            message = "Información obtenida con éxito",
            value = info
        )
    }

    @Operation(summary = "Invalida el token de actualización")
    @PostMapping("/logout")
    fun logout(@RequestBody token: TokenRequest): ResponseEntity<ApiResponse> {
        val tokenBlackList = tokenBlackListServiceImpl.logout(token)
        return ResponseUtil.buildSuccessResponse("Sesión cerrada con exito", tokenBlackList)
    }
}