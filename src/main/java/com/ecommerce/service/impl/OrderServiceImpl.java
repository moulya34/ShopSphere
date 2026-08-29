package com.ecommerce.service.impl;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dto.CheckoutDto;
import com.ecommerce.entity.Cart;
import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.OrderStatus;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.User;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.exception.ValidationException;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.OrderService;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Autowired
    public OrderServiceImpl(OrderRepository orderRepository,
                            CartRepository cartRepository,
                            ProductRepository productRepository,
                            UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Order placeOrder(Long userId, CheckoutDto checkoutDto) {
        validateCheckout(checkoutDto);

        User user = userRepository.findById(userId);
        if (user == null) {
            throw new ResourceNotFoundException("User not found.");
        }

        Cart cart = cartRepository.findByUserIdWithItems(userId);
        if (cart == null || cart.getItems().isEmpty()) {
            throw new ValidationException("Your cart is empty.");
        }

        Order order = new Order();
        order.setUser(user);
        order.setShippingAddress(checkoutDto.getShippingAddress().trim());
        order.setPhoneNumber(checkoutDto.getPhoneNumber().trim());
        order.setStatus(OrderStatus.PLACED);
        order.setTotalAmount(BigDecimal.ZERO);

        HashSet<CartItem> cartItems = new HashSet<CartItem>(cart.getItems());
        for (CartItem cartItem : cartItems) {
            Product product = cartItem.getProduct();
            if (!product.isActive()) {
                throw new ValidationException(product.getName() + " is no longer available.");
            }
            if (cartItem.getQuantity() > product.getStockQuantity()) {
                throw new ValidationException(product.getName() + " does not have enough stock.");
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(product.getPrice());
            order.addItem(orderItem);

            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            productRepository.update(product);
        }

        orderRepository.save(order);
        cart.clearItems();
        cartRepository.update(cart);
        return order;
    }

    @Override
    @Transactional(readOnly = true)
    public Order findOrderById(Long orderId) {
        Order order = orderRepository.findByIdWithItems(orderId);
        if (order == null) {
            throw new ResourceNotFoundException("Order not found.");
        }
        return order;
    }

    @Override
    @Transactional(readOnly = true)
    public Order findUserOrder(Long userId, Long orderId) {
        Order order = findOrderById(orderId);
        if (!order.getUser().getId().equals(userId)) {
            throw new ValidationException("You cannot view another user's order.");
        }
        return order;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> findOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> findAllOrders() {
        return orderRepository.findAllWithUsers();
    }

    @Override
    public void updateOrderStatus(Long orderId, OrderStatus status) {
        Order order = findOrderById(orderId);
        order.setStatus(status);
        orderRepository.update(order);
    }

    private void validateCheckout(CheckoutDto checkoutDto) {
        if (checkoutDto == null || isBlank(checkoutDto.getShippingAddress()) || isBlank(checkoutDto.getPhoneNumber())) {
            throw new ValidationException("Shipping address and phone number are required.");
        }
        if (checkoutDto.getShippingAddress().trim().length() < 10) {
            throw new ValidationException("Please enter a complete shipping address.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
