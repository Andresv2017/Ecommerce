package com.example.demo.catalog.controller;

import com.example.demo.catalog.entity.Category;
import com.example.demo.catalog.repository.CategoryRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "http://localhost:4200")
public class CategoryController {

    private final CategoryRepository repo;

    public CategoryController(CategoryRepository repo) {
        this.repo = repo;
    }

    // LISTAR TODAS
    @GetMapping
    public List<Category> findAll() {
        return repo.findAll();
    }

    // OBTENER POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Category> findById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREAR
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CategoryInput in) {
        if (repo.existsBySlug(in.slug)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("slug ya está en uso");
        }

        Category c = new Category();
        c.setName(in.name);
        c.setSlug(in.slug);
        c.setDescription(in.description);

        // parent opcional
        if (in.parentId != null) {
            Optional<Category> parent = repo.findById(in.parentId);
            parent.ifPresent(c::setParent);
        }

        Category saved = repo.save(c);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody CategoryInput in) {
        return repo.findById(id).map(c -> {
            // si cambia slug, valida unicidad
            if (!c.getSlug().equals(in.slug) && repo.existsBySlug(in.slug)) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("slug ya está en uso");
            }
            c.setName(in.name);
            c.setSlug(in.slug);
            c.setDescription(in.description);
            if (in.parentId != null) {
                repo.findById(in.parentId).ifPresent(c::setParent);
            } else {
                c.setParent(null);
            }
            return ResponseEntity.ok(repo.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return repo.findById(id).map(c -> {
            repo.delete(c);
            return ResponseEntity.ok().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }

    // --- DTO de entrada (simple) ---
    public static class CategoryInput {
        @NotBlank @Size(max = 140) public String name;
        @NotBlank @Size(max = 160) public String slug;
        public String description;
        public Long parentId; // opcional
    }
}
