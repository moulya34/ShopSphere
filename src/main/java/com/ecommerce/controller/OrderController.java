package com.ecommerce.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ecommerce.dto.CheckoutDto;
import com.ecommerce.dto.CurrentUserDto;
import com.ecommerce.entity.Cart;
import com.ecommerce.entity.Order;
import com.ecommerce.exception.ValidationException;
import com.ecommerce.service.CartService;
import com.ecommerce.service.OrderService;

@Controller
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;

    @Autowired
    public OrderController(OrderService orderService, CartService cartService) {
        this.orderService = orderService;
        this.cartService = cartService;
    }

    @GetMapping("/checkout")
    public String checkoutForm(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        CurrentUserDto currentUser = currentUser(session);
        if (currentUser == null) {
            return "redirect:/login";
        }
        Cart cart = cartService.getCartWithItems(currentUser.getId());
        if (cart.getItems().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Your cart is empty.");
            return "redirect:/cart";
        }
        model.addAttribute("cart", cart);
        model.addAttribute("checkout", new CheckoutDto());
        return "order/checkout";
    }

    @PostMapping("/checkout")
    public String placeOrder(@ModelAttribute("checkout") CheckoutDto checkoutDto,
                             HttpSession session,
                             Model model) {
        CurrentUserDto currentUser = currentUser(session);
        if (currentUser == null) {
            return "redirect:/login";
        }
        try {
            Order order = orderService.placeOrder(currentUser.getId(), checkoutDto);
            return "redirect:/orders/" + order.getId() + "/success";
        } catch (ValidationException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("cart", cartService.getCartWithItems(currentUser.getId()));
            return "order/checkout";
        }
    }

    @GetMapping("/orders")
    public String orderHistory(HttpSession session, Model model) {
        CurrentUserDto currentUser = currentUser(session);
        if (currentUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("orders", orderService.findOrdersByUser(currentUser.getId()));
        return "order/history";
    }

    @GetMapping("/orders/{id}")
    public String orderSummary(@PathVariable Long id, HttpSession session, Model model) {
        CurrentUserDto currentUser = currentUser(session);
        if (currentUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("order", orderService.findUserOrder(currentUser.getId(), id));
        return "order/summary";
    }

    @GetMapping("/orders/{id}/success")
    public String orderSuccess(@PathVariable Long id, HttpSession session, Model model) {
        CurrentUserDto currentUser = currentUser(session);
        if (currentUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("order", orderService.findUserOrder(currentUser.getId(), id));
        return "order/success";
    }

    private CurrentUserDto currentUser(HttpSession session) {
        return (CurrentUserDto) session.getAttribute("currentUser");
    }
}
