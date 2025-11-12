package com.example.demo.cart.service;

import com.example.demo.cart.entity.Cart;
import com.example.demo.cart.entity.CartItem;
import com.example.demo.cart.repository.CartItemRepository;
import com.example.demo.cart.repository.CartRepository;
import com.example.demo.catalog.entity.Product;
import com.example.demo.catalog.repository.ProductRepository;
import com.example.demo.user.entity.User;
import com.example.demo.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepo;
    private final CartItemRepository itemRepo;
    private final UserRepository userRepo;
    private final ProductRepository productRepo;

    @Override
    public Cart getOrCreate(Long userId) {
        return cartRepo.findByUser_Id(userId).orElseGet(() -> {
            User u = userRepo.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
            return cartRepo.save(Cart.builder().user(u).build());
        });
    }

    @Override
    public Cart addItem(Long userId, Long productId, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Cantidad inválida");

        Cart cart = getOrCreate(userId);
        Product p = productRepo.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        CartItem item = itemRepo.findByCart_IdAndProduct_Id(cart.getId(), p.getId())
                .orElse(CartItem.builder()
                        .cart(cart)
                        .product(p)
                        .unitPrice(p.getPrice()) // snapshot del precio
                        .quantity(0)
                        .build());

        item.setQuantity(item.getQuantity() + qty);
        itemRepo.save(item);

        return cartRepo.findById(cart.getId()).orElseThrow();
    }

    @Override
    public Cart updateQty(Long userId, Long productId, int qty) {
        Cart cart = getOrCreate(userId);
        CartItem item = itemRepo.findByCart_IdAndProduct_Id(cart.getId(), productId)
                .orElseThrow(() -> new IllegalArgumentException("Item no existe"));

        if (qty <= 0) {
            itemRepo.delete(item);
        } else {
            item.setQuantity(qty);
            itemRepo.save(item);
        }
        return cartRepo.findById(cart.getId()).orElseThrow();
    }

    @Override
    public Cart removeItem(Long userId, Long productId) {
        Cart cart = getOrCreate(userId);
        itemRepo.findByCart_IdAndProduct_Id(cart.getId(), productId)
                .ifPresent(itemRepo::delete);
        return cartRepo.findById(cart.getId()).orElseThrow();
    }

    @Override
    public Cart clear(Long userId) {
        Cart cart = getOrCreate(userId);
        itemRepo.deleteAll(itemRepo.findByCart_Id(cart.getId()));
        return cartRepo.findById(cart.getId()).orElseThrow();
    }
}
