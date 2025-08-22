package com.example.githubmanager.model

import jakarta.persistence.*

@Entity
@Table(name = "profiles")
data class Profile(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val name: String = "",
    val bio: String = "",
    val location: String = ""
)
