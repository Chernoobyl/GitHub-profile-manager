package com.example.githubmanager.controller

import com.example.githubmanager.service.JwtService
import com.example.githubmanager.repository.UserRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.*

data class AuthRequest(val username: String, val password: String)
data class AuthResponse(val token: String)

@RestController
@RequestMapping("/auth")
class AuthController(
    private val jwtService: JwtService,
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) {
    @PostMapping("/login")
    fun login(@RequestBody req: AuthRequest): AuthResponse {
        val user = userRepository.findByUsername(req.username)
            ?: throw RuntimeException("Invalid user")
        if (!passwordEncoder.matches(req.password, user.password))
            throw RuntimeException("Invalid password")
        return AuthResponse(jwtService.generateToken(user.username))
    }
}
