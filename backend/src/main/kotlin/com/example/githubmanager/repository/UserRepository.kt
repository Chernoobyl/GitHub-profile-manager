package com.example.githubmanager.repository

import com.example.githubmanager.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long>
