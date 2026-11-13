package com.example.newsbackend.config
import javax.crypto.SecretKey
import javax.crypto.spec.SecretKeySpec
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.oauth2.jose.jws.MacAlgorithm
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder
import com.nimbusds.jose.jwk.source.ImmutableSecret

@Configuration
class JwtConfig(
    @Value("\${app.jwt.secret}")
    private val secret: String
) {

    @Bean
    fun jwtSecretKey(): SecretKey {
        val keyBytes = java.util.Base64.getDecoder().decode(secret)

        require(keyBytes.size >= 32) {
            "JWT secret must contain at least 32 bytes"
        }

        return SecretKeySpec(keyBytes, "HmacSHA256")
    }

    @Bean
    fun jwtEncoder(secretKey: SecretKey): JwtEncoder {
        return NimbusJwtEncoder(
            ImmutableSecret(secretKey)
        )
    }

    @Bean
    fun jwtDecoder(secretKey: SecretKey): JwtDecoder {
        return NimbusJwtDecoder
            .withSecretKey(secretKey)
            .macAlgorithm(MacAlgorithm.HS256)
            .build()
    }
}