package com.example.demo.catalog.controller;

import com.example.demo.catalog.entity.Product;
import com.example.demo.catalog.repository.ProductRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200") // como en el documento
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    // READ ALL
    @GetMapping
    public List<Product> findAll() {
        return repo.findAll();
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Product> findById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product p) {
        // pequeño refuerzo: si te interesa validar slug único antes:
        // if (repo.existsBySlug(p.getSlug())) return ResponseEntity.status(HttpStatus.CONFLICT).build();
        Product saved = repo.save(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product in) {
        return repo.findById(id)
                .map(p -> {
                    p.setCategory(in.getCategory());
                    p.setName(in.getName());
                    p.setSlug(in.getSlug());
                    p.setSku(in.getSku());
                    p.setBrand(in.getBrand());
                    p.setShortDescription(in.getShortDescription());
                    p.setLongDescription(in.getLongDescription());
                    p.setPrice(in.getPrice());
                    p.setStock(in.getStock());
                    p.setActive(in.getActive());
                    return ResponseEntity.ok(repo.save(p));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return repo.findById(id)
                .map(p -> { repo.delete(p); return ResponseEntity.ok().<Void>build(); })
                .orElse(ResponseEntity.notFound().build());
    }
}

