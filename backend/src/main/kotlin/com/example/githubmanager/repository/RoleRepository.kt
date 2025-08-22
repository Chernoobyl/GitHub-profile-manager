package com.example.githubmanager.repository

import com.example.githubmanager.entity.Role
import org.springframework.data.jpa.repository.JpaRepository

interface RoleRepository : JpaRepository<Role, Long>
