package com.example.githubmanager.repository

import com.example.githubmanager.model.Profile
import org.springframework.data.jpa.repository.JpaRepository

interface ProfileRepository : JpaRepository<Profile, Long>
