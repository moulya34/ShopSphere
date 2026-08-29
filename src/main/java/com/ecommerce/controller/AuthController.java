package com.ecommerce.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ecommerce.dto.CurrentUserDto;
import com.ecommerce.dto.LoginDto;
import com.ecommerce.dto.RegistrationDto;
import com.ecommerce.entity.User;
import com.ecommerce.exception.ValidationException;
import com.ecommerce.service.UserService;

@Controller
public class AuthController {

    private final UserService userService;

    @Autowired
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String registerForm(Model model, HttpSession session) {
        if (session.getAttribute("currentUser") != null) {
            return "redirect:/products";
        }
        model.addAttribute("registration", new RegistrationDto());
        return "user/register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("registration") RegistrationDto registrationDto,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        try {
            userService.register(registrationDto);
            redirectAttributes.addFlashAttribute("success", "Account created successfully. Please sign in.");
            return "redirect:/login";
        } catch (ValidationException ex) {
            model.addAttribute("error", ex.getMessage());
            return "user/register";
        }
    }

    @GetMapping("/login")
    public String loginForm(Model model, HttpSession session) {
        CurrentUserDto currentUser = (CurrentUserDto) session.getAttribute("currentUser");
        if (currentUser != null) {
            return currentUser.isAdmin() ? "redirect:/admin/dashboard" : "redirect:/products";
        }
        model.addAttribute("login", new LoginDto());
        return "user/login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute("login") LoginDto loginDto,
                        HttpSession session,
                        Model model,
                        RedirectAttributes redirectAttributes) {
        try {
            User user = userService.authenticate(loginDto);
            CurrentUserDto currentUser = userService.toCurrentUser(user);
            session.setAttribute("currentUser", currentUser);
            redirectAttributes.addFlashAttribute("success", "Welcome back, " + currentUser.getFullName() + ".");
            return currentUser.isAdmin() ? "redirect:/admin/dashboard" : "redirect:/products";
        } catch (ValidationException ex) {
            model.addAttribute("error", ex.getMessage());
            return "user/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("success", "You have been signed out.");
        return "redirect:/login";
    }
}
