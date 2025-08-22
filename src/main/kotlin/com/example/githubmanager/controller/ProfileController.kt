package com.example.githubmanager.controller

import com.example.githubmanager.model.Profile
import com.example.githubmanager.repository.ProfileRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/profiles")
class ProfileController(
    private val repo: ProfileRepository
) {
    @GetMapping fun all(): List<Profile> = repo.findAll()
    @PostMapping fun create(@RequestBody p: Profile): Profile = repo.save(p)
    @GetMapping("/{id}") fun get(@PathVariable id: Long): Profile = repo.findById(id).orElseThrow()
    @PutMapping("/{id}") fun update(@PathVariable id: Long, @RequestBody p: Profile): Profile =
        repo.save(p.copy(id = id))
    @DeleteMapping("/{id}") fun delete(@PathVariable id: Long) = repo.deleteById(id)
}
