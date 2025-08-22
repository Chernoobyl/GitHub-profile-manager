package com.example.githubmanager.service

import com.example.githubmanager.entity.User
import com.example.githubmanager.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepository) {
    fun getAllUsers(): List<User> = userRepository.findAll()
    fun createUser(user: User): User = userRepository.save(user)
}
