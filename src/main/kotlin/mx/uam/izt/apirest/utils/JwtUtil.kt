package mx.uam.izt.apirest.utils

import mx.uam.izt.apirest.services.implementations.CustomUserDetails
import io.jsonwebtoken.ExpiredJwtException
import io.jsonwebtoken.JwtException
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Component
import java.util.Date
import java.util.UUID
import javax.crypto.SecretKey

@Component
class JwtUtil(
    @Value("\${JWT_SECRET}") private val secret: String,
) {
    private val key: SecretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret))
    private val expirationATMs = 240000
    private val expirationRTMs = 300000

    private fun generateAccessToken(
        customUserDetails: CustomUserDetails,
        now: Date,
    ): String {
        val expirationDate = Date(now.time + expirationATMs)
        val claims =
            mapOf(
                "sub" to customUserDetails.getId().toString(),
                "username" to customUserDetails.getUsername(),
                "authorities" to customUserDetails.getAuthorities(),
            )

        return Jwts
            .builder()
            .issuedAt(now)
            .expiration(expirationDate)
            .claims(claims)
            .signWith(key, Jwts.SIG.HS256)
            .compact()
    }

    private fun generateRefreshToken(
        customUserDetails: CustomUserDetails,
        now: Date,
    ): String {
        val expirationDate = Date(now.time + expirationRTMs)
        val jit = UUID.randomUUID()
        val claims =
            mapOf(
                "user_id" to customUserDetails.getId().toString(),
                "username" to customUserDetails.getUsername(),
                "token_type" to "refresh",
                "jti" to jit.toString(),
            )

        return Jwts
            .builder()
            .issuedAt(now)
            .expiration(expirationDate)
            .claims(claims)
            .signWith(key, Jwts.SIG.HS256)
            .compact()
    }

    fun createTokens(customUserDetails: CustomUserDetails): Map<String, String> {
        val now = Date()
        val accessToken = generateAccessToken(customUserDetails, now)
        val refreshToken = generateRefreshToken(customUserDetails, now)

        return mapOf(
            "access_token" to accessToken,
            "refresh_token" to refreshToken,
        )
    }

    fun updateAccessToken(customUserDetails: CustomUserDetails): Map<String, String> {
        val now = Date()
        val accessToken = generateAccessToken(customUserDetails, now)
        return mapOf("access_token" to accessToken)
    }

    fun extractUsername(token: String): String? =
        try {
            val claims =
                Jwts
                    .parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .payload

            claims["username"] as? String
        } catch (e: ExpiredJwtException) {
            throw e
        } catch (e: JwtException) {
            throw e
        }

    private fun typeToken(token: String): String? =
        try {
            val claims =
                Jwts
                    .parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .payload

            claims["token_type"] as? String
        } catch (e: Exception) {
            throw e
        }

    fun isRefreshToken(token: String): Boolean {
        val type = typeToken(token)
        print(type)
        return type == "refresh"
    }

    fun isAccessToken(token: String): Boolean {
        val type = typeToken(token)
        return type == null
    }

    fun isTokenExpired(token: String): Boolean =
        try {
            val claims =
                Jwts
                    .parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .payload

            val expiration = claims.expiration
            expiration.before(Date())
        } catch (e: Exception) {
            throw e
        }

    fun isValidToken(
        token: String,
        userDetails: UserDetails,
    ): Boolean {
        val username = extractUsername(token)
        return username == userDetails.username
    }

    fun claimsOfRefreshToken(token: String): Map<String, Any> =
        try {
            val claims =
                Jwts
                    .parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .payload

            val jti = claims["jti"] as? String ?: throw IllegalArgumentException("Claim 'jti' no válido")
            val userId = claims["user_id"] as? String ?: throw IllegalArgumentException("Claim 'user_id' no válido")
            val expiration = claims.expiration ?: throw IllegalArgumentException("Claim 'expiration' no válido")

            mapOf(
                "jti" to jti,
                "user_id" to userId,
                "expires_at" to expiration, // <- Mantenemos como Date
            )
        } catch (e: Exception) {
            throw e
        }

    fun getInfo(token: String): Map<String, String?> =
        try {
            val claims =
                Jwts
                    .parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .payload
            val sub = claims["sub"] as? String
            val username = claims["username"] as? String
            val authorities = claims["authorities"] as? String

            mapOf(
                "sub" to sub,
                "username" to username,
                "authorities" to authorities,
            )
        } catch (e: Exception) {
            throw e
        }
}
