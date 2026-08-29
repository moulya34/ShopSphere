package com.ecommerce.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ecommerce.dto.CurrentUserDto;
import com.ecommerce.exception.ValidationException;
import com.ecommerce.service.CartService;

@Controller
public class CartController {

    private final CartService cartService;

    @Autowired
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        CurrentUserDto currentUser = requireUser(session);
        if (currentUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("cart", cartService.getCartWithItems(currentUser.getId()));
        return "cart/cart";
    }

    @PostMapping("/cart/add")
    public String addToCart(@RequestParam Long productId,
                            @RequestParam(defaultValue = "1") int quantity,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        CurrentUserDto currentUser = requireUser(session);
        if (currentUser == null) {
            redirectAttributes.addFlashAttribute("error", "Please sign in to add products to your cart.");
            return "redirect:/login";
        }
        try {
            cartService.addToCart(currentUser.getId(), productId, quantity);
            redirectAttributes.addFlashAttribute("success", "Product added to cart.");
        } catch (ValidationException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/cart";
    }

    @PostMapping("/cart/items/{itemId}/update")
    public String updateQuantity(@PathVariable Long itemId,
                                 @RequestParam int quantity,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        CurrentUserDto currentUser = requireUser(session);
        if (currentUser == null) {
            return "redirect:/login";
        }
        try {
            cartService.updateQuantity(currentUser.getId(), itemId, quantity);
            redirectAttributes.addFlashAttribute("success", "Cart updated.");
        } catch (ValidationException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/cart";
    }

    @PostMapping("/cart/items/{itemId}/remove")
    public String removeItem(@PathVariable Long itemId,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        CurrentUserDto currentUser = requireUser(session);
        if (currentUser == null) {
            return "redirect:/login";
        }
        cartService.removeItem(currentUser.getId(), itemId);
        redirectAttributes.addFlashAttribute("success", "Item removed from cart.");
        return "redirect:/cart";
    }

    private CurrentUserDto requireUser(HttpSession session) {
        return (CurrentUserDto) session.getAttribute("currentUser");
    }
}
