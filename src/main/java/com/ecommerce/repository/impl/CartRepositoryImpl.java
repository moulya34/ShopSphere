package com.ecommerce.repository.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ecommerce.entity.Cart;
import com.ecommerce.repository.CartRepository;

@Repository
public class CartRepositoryImpl extends AbstractHibernateRepository<Cart, Long> implements CartRepository {

    public CartRepositoryImpl() {
        super(Cart.class);
    }

    @Override
    public Cart findByUserId(Long userId) {
        List<Cart> carts = currentSession()
                .createQuery("select c from Cart c where c.user.id = :userId", Cart.class)
                .setParameter("userId", userId)
                .getResultList();
        return carts.isEmpty() ? null : carts.get(0);
    }

    @Override
    public Cart findByUserIdWithItems(Long userId) {
        List<Cart> carts = currentSession()
                .createQuery("select distinct c from Cart c left join fetch c.items i left join fetch i.product p left join fetch p.category where c.user.id = :userId", Cart.class)
                .setParameter("userId", userId)
                .getResultList();
        return carts.isEmpty() ? null : carts.get(0);
    }
}
