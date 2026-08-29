package com.ecommerce.repository.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ecommerce.entity.CartItem;
import com.ecommerce.repository.CartItemRepository;

@Repository
public class CartItemRepositoryImpl extends AbstractHibernateRepository<CartItem, Long> implements CartItemRepository {

    public CartItemRepositoryImpl() {
        super(CartItem.class);
    }

    @Override
    public CartItem findByCartIdAndProductId(Long cartId, Long productId) {
        List<CartItem> items = currentSession()
                .createQuery("select i from CartItem i where i.cart.id = :cartId and i.product.id = :productId", CartItem.class)
                .setParameter("cartId", cartId)
                .setParameter("productId", productId)
                .getResultList();
        return items.isEmpty() ? null : items.get(0);
    }
}
