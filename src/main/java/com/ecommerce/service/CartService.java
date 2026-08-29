package com.ecommerce.service;

import com.ecommerce.entity.Cart;

public interface CartService {

    Cart getOrCreateCart(Long userId);

    Cart getCartWithItems(Long userId);

    void addToCart(Long userId, Long productId, int quantity);

    void updateQuantity(Long userId, Long itemId, int quantity);

    void removeItem(Long userId, Long itemId);

    void clearCart(Long userId);
}
