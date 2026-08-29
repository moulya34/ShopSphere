package com.ecommerce.repository;

import com.ecommerce.entity.CartItem;

public interface CartItemRepository extends GenericRepository<CartItem, Long> {

    CartItem findByCartIdAndProductId(Long cartId, Long productId);
}
