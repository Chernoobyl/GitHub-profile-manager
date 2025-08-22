package com.example.githubmanager.controller

import com.example.githubmanager.entity.Role
import com.example.githubmanager.entity.User
import com.example.githubmanager.service.UserService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
class UserController(private val userService: UserService) {

    @PostMapping
    fun createUser(@RequestBody user: User): User = userService.createUser(user)

    @PostMapping("/roles")
    fun createRole(@RequestBody role: Role): Role = userService.createRole(role)

    @PostMapping("/{userId}/roles/{roleId}")
    fun assignRole(@PathVariable userId: Long, @PathVariable roleId: Long): User =
        userService.assignRole(userId, roleId)

    @GetMapping
    fun getAllUsers(): List<User> = userService.getAllUsers()

    @GetMapping("/health")
    fun health(): String = "OK"
}
