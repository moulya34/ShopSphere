package com.ecommerce.repository;

import java.util.List;

import com.ecommerce.entity.Order;

public interface OrderRepository extends GenericRepository<Order, Long> {

    Order findByIdWithItems(Long id);

    List<Order> findByUserId(Long userId);

    List<Order> findAllWithUsers();
}
