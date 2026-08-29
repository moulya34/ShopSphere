package com.ecommerce.repository;

import com.ecommerce.entity.Cart;

public interface CartRepository extends GenericRepository<Cart, Long> {

    Cart findByUserId(Long userId);

    Cart findByUserIdWithItems(Long userId);
}
