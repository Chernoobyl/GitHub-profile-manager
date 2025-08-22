package com.example.githubmanager

import com.example.githubmanager.model.Profile
import com.example.githubmanager.repository.ProfileRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class ProfileRepositoryTests(@Autowired val repository: ProfileRepository) {

    @Test
    fun testCreateAndFindProfile() {
        val profile = Profile(name = "Rafael", email = "rafael@test.com", bio = "Backend dev")
        val saved = repository.save(profile)
        val found = repository.findById(saved.id).get()
        assertEquals("Rafael", found.name)
    }
}
