package com.example.newsbackend.service

import java.time.Instant
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.oauth2.jose.jws.MacAlgorithm
import org.springframework.security.oauth2.jwt.JwtClaimsSet
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.JwtEncoderParameters
import org.springframework.security.oauth2.jwt.JwsHeader
import org.springframework.stereotype.Service

@Service
class JwtService(
    private val jwtEncoder: JwtEncoder,

    @Value($$"${app.jwt.issuer}")
    private val issuer: String,

    @Value($$"${app.jwt.expiration-seconds}")
    private val expirationSeconds: Long
) {

    fun generateToken(
        userId: Long,
        email: String,
        role: String
    ): String {

        val now = Instant.now()

        val claims = JwtClaimsSet.builder()
            .issuer(issuer)
            .subject(userId.toString())
            .issuedAt(now)
            .expiresAt(now.plusSeconds(expirationSeconds))
            .claim("email", email)
            .claim("role", role)
            .build()

        val header = JwsHeader
            .with(MacAlgorithm.HS256)
            .build()

        return jwtEncoder.encode(
            JwtEncoderParameters.from(header, claims)
        ).tokenValue
    }

    fun getExpirationSeconds(): Long {
        return expirationSeconds
    }
}