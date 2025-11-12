package com.example.demo.user.controller;

import com.example.demo.user.entity.Role;
import com.example.demo.user.repository.RoleRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@CrossOrigin(origins = "http://localhost:4200")
public class RoleController {

    private final RoleRepository repo;

    public RoleController(RoleRepository repo) {
        this.repo = repo;
    }

    // LISTAR
    @GetMapping
    public List<Role> all() {
        return repo.findAll();
    }

    // CREAR
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody RoleInput in) {
        if (repo.existsByName(in.name)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Rol ya existe");
        }
        Role saved = repo.save(Role.builder().name(in.name).build());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Data
    static class RoleInput { @NotBlank String name; }
}
