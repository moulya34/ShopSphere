package com.ecommerce.service;

import java.util.List;

import com.ecommerce.dto.CheckoutDto;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderStatus;

public interface OrderService {

    Order placeOrder(Long userId, CheckoutDto checkoutDto);

    Order findOrderById(Long orderId);

    Order findUserOrder(Long userId, Long orderId);

    List<Order> findOrdersByUser(Long userId);

    List<Order> findAllOrders();

    void updateOrderStatus(Long orderId, OrderStatus status);
}
