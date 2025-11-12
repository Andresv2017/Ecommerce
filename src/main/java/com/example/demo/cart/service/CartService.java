package com.example.demo.cart.service;

import com.example.demo.cart.entity.Cart;

public interface CartService {
    Cart getOrCreate(Long userId);
    Cart addItem(Long userId, Long productId, int qty);
    Cart updateQty(Long userId, Long productId, int qty);
    Cart removeItem(Long userId, Long productId);
    Cart clear(Long userId);
}
