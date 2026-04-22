package mx.uam.izt.apirest.services.implementations

import mx.uam.izt.apirest.dtos.TokenRequest
import mx.uam.izt.apirest.models.TokenBlackList
import mx.uam.izt.apirest.repositories.token.TokenBlackListRepository
import mx.uam.izt.apirest.services.interfaces.TokenBlackListService
import mx.uam.izt.apirest.utils.JwtUtil
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.Date
import java.util.UUID

@Service
class TokenBlackListServiceImpl(
    val jwtUtil: JwtUtil,
    val tokenBlackListRepository: TokenBlackListRepository,
) : TokenBlackListService {
    override fun logout(token: TokenRequest): TokenBlackList {
        if (!jwtUtil.isRefreshToken(token.token)) {
            throw IllegalArgumentException("El token no es un refresh token válido")
        }

        if (jwtUtil.isTokenExpired(token.token)) {
            throw IllegalStateException("El token ya ha expirado")
        }

        val claims = jwtUtil.claimsOfRefreshToken(token.token)
        val now = LocalDateTime.now()

        val jtiStr = claims["jti"] as? String ?: throw IllegalArgumentException("Claim 'jti' inválido o ausente")
        val userId = claims["user_id"] as? String ?: throw IllegalArgumentException("Claim 'user_id' inválido o ausente")
        val expirationDate = claims["expires_at"] as? Date ?: throw IllegalArgumentException("Claim 'expires_at' inválido o ausente")

        val expiration =
            expirationDate
                .toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime()

        val tokenBlackList =
            TokenBlackList(
                UUID.randomUUID(),
                jtiStr,
                UUID.fromString(userId),
                now,
                expiration,
                "logout",
            )

        return tokenBlackListRepository.save(tokenBlackList)
    }

    override fun isATokenValid(token: TokenRequest): Boolean {
        val claims = jwtUtil.claimsOfRefreshToken(token.token)
        val jti = claims.get("jti").toString()
        return !tokenBlackListRepository.findByJti(jti).isPresent
    }
}
