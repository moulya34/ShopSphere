package com.ecommerce.repository.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ecommerce.entity.Order;
import com.ecommerce.repository.OrderRepository;

@Repository
public class OrderRepositoryImpl extends AbstractHibernateRepository<Order, Long> implements OrderRepository {

    public OrderRepositoryImpl() {
        super(Order.class);
    }

    @Override
    public List<Order> findAll() {
        return findAllWithUsers();
    }

    @Override
    public Order findByIdWithItems(Long id) {
        List<Order> orders = currentSession()
                .createQuery("select distinct o from CustomerOrder o join fetch o.user left join fetch o.items i left join fetch i.product p left join fetch p.category where o.id = :id", Order.class)
                .setParameter("id", id)
                .getResultList();
        return orders.isEmpty() ? null : orders.get(0);
    }

    @Override
    public List<Order> findByUserId(Long userId) {
        return currentSession()
                .createQuery("select distinct o from CustomerOrder o left join fetch o.items i left join fetch i.product where o.user.id = :userId order by o.createdAt desc", Order.class)
                .setParameter("userId", userId)
                .getResultList();
    }

    @Override
    public List<Order> findAllWithUsers() {
        return currentSession()
                .createQuery("select distinct o from CustomerOrder o join fetch o.user left join fetch o.items order by o.createdAt desc", Order.class)
                .getResultList();
    }
}
