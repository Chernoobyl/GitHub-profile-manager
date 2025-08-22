package com.example.githubmanager.service

import com.example.githubmanager.entity.Role
import com.example.githubmanager.entity.User
import com.example.githubmanager.repository.RoleRepository
import com.example.githubmanager.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
    private val roleRepository: RoleRepository
) {
    fun createUser(user: User): User = userRepository.save(user)

    fun createRole(role: Role): Role = roleRepository.save(role)

    fun assignRole(userId: Long, roleId: Long): User {
        val user = userRepository.findById(userId).orElseThrow()
        val role = roleRepository.findById(roleId).orElseThrow()
        user.roles.add(role)
        return userRepository.save(user)
    }

    fun getAllUsers(): List<User> = userRepository.findAll()
}
