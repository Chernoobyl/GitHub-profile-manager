package com.example.githubmanager.service

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import org.springframework.stereotype.Service
import java.util.*

@Service
class JwtService {
    private val secret = "mysecretkey"
    private val expiration = 1000 * 60 * 60

    fun generateToken(username: String): String =
        Jwts.builder()
            .setSubject(username)
            .setIssuedAt(Date())
            .setExpiration(Date(System.currentTimeMillis() + expiration))
            .signWith(SignatureAlgorithm.HS256, secret.toByteArray())
            .compact()

    fun extractUsername(token: String): String? =
        try {
            Jwts.parser().setSigningKey(secret.toByteArray())
                .parseClaimsJws(token).body.subject
        } catch (e: Exception) { null }
}
