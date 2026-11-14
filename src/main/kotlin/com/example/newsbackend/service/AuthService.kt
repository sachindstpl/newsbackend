package com.example.newsbackend.service

import com.example.newsbackend.dto.AuthResponse
import com.example.newsbackend.dto.LoginRequest
import com.example.newsbackend.dto.RegisterRequest
import com.example.newsbackend.model.User
import com.example.newsbackend.repository.UserRepository
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService
) {

    @Transactional
    fun register(request: RegisterRequest): AuthResponse {

        if (userRepository.existsByEmail(request.email)) {
            throw ResponseStatusException(
                HttpStatus.CONFLICT,
                "An account with this email already exists"
            )
        }

        val user = User(
            name = request.name,
            email = request.email,
            passwordHash = passwordEncoder.encode(request.password),
            role = "USER"
        )

        val savedUser = userRepository.save(user)

        return AuthResponse(
            accessToken = jwtService.generateToken(
                userId = requireNotNull(savedUser.id),
                email = savedUser.email,
                role = savedUser.role
            ),
            expiresInSeconds = jwtService.getExpirationSeconds()
        )
    }

    @Transactional(readOnly = true)
    fun login(request: LoginRequest): AuthResponse {

        val user = userRepository.findByEmail(request.email)
            .orElseThrow {
                ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid email or password"
                )
            }

        val storedHash = user.passwordHash

        if (
            storedHash == null ||
            !passwordEncoder.matches(request.password, storedHash)
        ) {
            throw ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid email or password"
            )
        }

        return AuthResponse(
            accessToken = jwtService.generateToken(
                userId = requireNotNull(user.id),
                email = user.email,
                role = user.role
            ),
            expiresInSeconds = jwtService.getExpirationSeconds()
        )
    }
}