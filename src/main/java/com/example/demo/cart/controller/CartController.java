package com.example.demo.cart.controller;

import com.example.demo.cart.entity.Cart;
import com.example.demo.cart.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carts")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class CartController {

    private final CartService service;

    // Obtener o crear el carrito de un usuario
    @GetMapping("/{userId}")
    public Cart get(@PathVariable Long userId) {
        return service.getOrCreate(userId);
    }

    // Agregar item (qty por query param; default 1)
    @PostMapping("/{userId}/items/{productId}")
    public Cart add(@PathVariable Long userId,
                    @PathVariable Long productId,
                    @RequestParam(defaultValue = "1") int qty) {
        return service.addItem(userId, productId, qty);
    }

    // Cambiar cantidad
    @PutMapping("/{userId}/items/{productId}")
    public Cart update(@PathVariable Long userId,
                       @PathVariable Long productId,
                       @RequestParam int qty) {
        return service.updateQty(userId, productId, qty);
    }

    // Quitar un item
    @DeleteMapping("/{userId}/items/{productId}")
    public Cart remove(@PathVariable Long userId,
                       @PathVariable Long productId) {
        return service.removeItem(userId, productId);
    }

    // Vaciar carrito
    @DeleteMapping("/{userId}/items")
    public Cart clear(@PathVariable Long userId) {
        return service.clear(userId);
    }
}
