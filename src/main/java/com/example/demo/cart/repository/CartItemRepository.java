package com.example.demo.cart.repository;

import com.example.demo.cart.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    // buscar por cart.id y product.id
    Optional<CartItem> findByCart_IdAndProduct_Id(Long cartId, Long productId);

    // listar por cart.id
    List<CartItem> findByCart_Id(Long cartId);
}
