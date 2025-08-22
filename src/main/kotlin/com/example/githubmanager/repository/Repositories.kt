package com.example.githubmanager.repository

import com.example.githubmanager.model.User
import com.example.githubmanager.model.Profile
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long> {
    fun findByUsername(username: String): User?
}

interface ProfileRepository : JpaRepository<Profile, Long>
