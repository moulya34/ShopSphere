package com.ecommerce.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.entity.Cart;
import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.User;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.exception.ValidationException;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.CartService;

@Service
@Transactional
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Autowired
    public CartServiceImpl(CartRepository cartRepository,
                           CartItemRepository cartItemRepository,
                           ProductRepository productRepository,
                           UserRepository userRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Cart getOrCreateCart(Long userId) {
        User user = userRepository.findById(userId);
        if (user == null) {
            throw new ResourceNotFoundException("User not found.");
        }
        Cart cart = cartRepository.findByUserId(userId);
        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
            cartRepository.save(cart);
        }
        return cart;
    }

    @Override
    public Cart getCartWithItems(Long userId) {
        Cart cart = cartRepository.findByUserIdWithItems(userId);
        return cart == null ? getOrCreateCart(userId) : cart;
    }

    @Override
    public void addToCart(Long userId, Long productId, int quantity) {
        if (quantity <= 0) {
            throw new ValidationException("Quantity must be at least 1.");
        }

        Product product = productRepository.findById(productId);
        if (product == null || !product.isActive()) {
            throw new ResourceNotFoundException("Product not found.");
        }
        if (quantity > product.getStockQuantity()) {
            throw new ValidationException("Requested quantity exceeds available stock.");
        }

        Cart cart = getOrCreateCart(userId);
        CartItem existingItem = cartItemRepository.findByCartIdAndProductId(cart.getId(), productId);
        if (existingItem == null) {
            CartItem item = new CartItem();
            item.setProduct(product);
            item.setQuantity(quantity);
            cart.addItem(item);
            cartItemRepository.save(item);
        } else {
            int newQuantity = existingItem.getQuantity() + quantity;
            if (newQuantity > product.getStockQuantity()) {
                throw new ValidationException("Cart quantity exceeds available stock.");
            }
            existingItem.setQuantity(newQuantity);
            cartItemRepository.update(existingItem);
        }
    }

    @Override
    public void updateQuantity(Long userId, Long itemId, int quantity) {
        CartItem item = findOwnedCartItem(userId, itemId);
        if (quantity <= 0) {
            Cart cart = item.getCart();
            cart.removeItem(item);
            cartRepository.update(cart);
            return;
        }
        if (quantity > item.getProduct().getStockQuantity()) {
            throw new ValidationException("Quantity exceeds available stock.");
        }
        item.setQuantity(quantity);
        cartItemRepository.update(item);
    }

    @Override
    public void removeItem(Long userId, Long itemId) {
        CartItem item = findOwnedCartItem(userId, itemId);
        Cart cart = item.getCart();
        cart.removeItem(item);
        cartRepository.update(cart);
    }

    @Override
    public void clearCart(Long userId) {
        Cart cart = cartRepository.findByUserIdWithItems(userId);
        if (cart != null) {
            cart.clearItems();
            cartRepository.update(cart);
        }
    }

    private CartItem findOwnedCartItem(Long userId, Long itemId) {
        CartItem item = cartItemRepository.findById(itemId);
        if (item == null) {
            throw new ResourceNotFoundException("Cart item not found.");
        }
        if (!item.getCart().getUser().getId().equals(userId)) {
            throw new ValidationException("You cannot modify another user's cart.");
        }
        return item;
    }
}
