package com.ecommerce.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ecommerce.dto.CategoryDto;
import com.ecommerce.dto.CurrentUserDto;
import com.ecommerce.dto.ProductDto;
import com.ecommerce.entity.OrderStatus;
import com.ecommerce.exception.ValidationException;
import com.ecommerce.service.CategoryService;
import com.ecommerce.service.OrderService;
import com.ecommerce.service.ProductService;
import com.ecommerce.service.UserService;

@Controller
public class AdminController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final OrderService orderService;
    private final UserService userService;

    @Autowired
    public AdminController(ProductService productService,
                           CategoryService categoryService,
                           OrderService orderService,
                           UserService userService) {
        this.productService = productService;
        this.categoryService = categoryService;
        this.orderService = orderService;
        this.userService = userService;
    }

    @GetMapping("/admin/dashboard")
    public String dashboard(HttpSession session, Model model) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        model.addAttribute("products", productService.findAllProducts());
        model.addAttribute("orders", orderService.findAllOrders());
        model.addAttribute("users", userService.findAllUsers());
        model.addAttribute("categories", categoryService.findAllCategories());
        return "admin/dashboard";
    }

    @GetMapping("/admin/products")
    public String manageProducts(HttpSession session, Model model) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        model.addAttribute("products", productService.findAllProducts());
        return "admin/products";
    }

    @GetMapping("/admin/products/new")
    public String newProduct(HttpSession session, Model model) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        model.addAttribute("product", new ProductDto());
        model.addAttribute("categories", categoryService.findAllCategories());
        model.addAttribute("pageTitle", "Add Product");
        return "admin/product-form";
    }

    @PostMapping("/admin/products")
    public String createProduct(@ModelAttribute("product") ProductDto productDto,
                                HttpSession session,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        try {
            productService.saveProduct(productDto);
            redirectAttributes.addFlashAttribute("success", "Product created.");
            return "redirect:/admin/products";
        } catch (ValidationException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("categories", categoryService.findAllCategories());
            model.addAttribute("pageTitle", "Add Product");
            return "admin/product-form";
        }
    }

    @GetMapping("/admin/products/{id}/edit")
    public String editProduct(@PathVariable Long id, HttpSession session, Model model) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        model.addAttribute("product", productService.toDto(productService.findById(id)));
        model.addAttribute("categories", categoryService.findAllCategories());
        model.addAttribute("pageTitle", "Edit Product");
        return "admin/product-form";
    }

    @PostMapping("/admin/products/{id}/edit")
    public String updateProduct(@PathVariable Long id,
                                @ModelAttribute("product") ProductDto productDto,
                                HttpSession session,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        try {
            productService.updateProduct(id, productDto);
            redirectAttributes.addFlashAttribute("success", "Product updated.");
            return "redirect:/admin/products";
        } catch (ValidationException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("categories", categoryService.findAllCategories());
            model.addAttribute("pageTitle", "Edit Product");
            return "admin/product-form";
        }
    }

    @PostMapping("/admin/products/{id}/delete")
    public String deleteProduct(@PathVariable Long id,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        productService.deleteProduct(id);
        redirectAttributes.addFlashAttribute("success", "Product disabled.");
        return "redirect:/admin/products";
    }

    @GetMapping("/admin/categories")
    public String manageCategories(HttpSession session, Model model) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        model.addAttribute("category", new CategoryDto());
        model.addAttribute("categories", categoryService.findAllCategories());
        return "admin/categories";
    }

    @PostMapping("/admin/categories")
    public String saveCategory(@ModelAttribute("category") CategoryDto categoryDto,
                               HttpSession session,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        try {
            categoryService.saveCategory(categoryDto);
            redirectAttributes.addFlashAttribute("success", "Category saved.");
            return "redirect:/admin/categories";
        } catch (ValidationException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("categories", categoryService.findAllCategories());
            return "admin/categories";
        }
    }

    @PostMapping("/admin/categories/{id}/delete")
    public String deleteCategory(@PathVariable Long id,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        try {
            categoryService.deleteCategory(id);
            redirectAttributes.addFlashAttribute("success", "Category deleted.");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", "Category cannot be deleted while products use it.");
        }
        return "redirect:/admin/categories";
    }

    @GetMapping("/admin/orders")
    public String manageOrders(HttpSession session, Model model) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        model.addAttribute("orders", orderService.findAllOrders());
        model.addAttribute("statuses", OrderStatus.values());
        return "admin/orders";
    }

    @PostMapping("/admin/orders/{id}/status")
    public String updateOrderStatus(@PathVariable Long id,
                                    @RequestParam OrderStatus status,
                                    HttpSession session,
                                    RedirectAttributes redirectAttributes) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        orderService.updateOrderStatus(id, status);
        redirectAttributes.addFlashAttribute("success", "Order status updated.");
        return "redirect:/admin/orders";
    }

    @GetMapping("/admin/users")
    public String manageUsers(HttpSession session, Model model) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        model.addAttribute("users", userService.findAllUsers());
        return "admin/users";
    }

    @PostMapping("/admin/users/{id}/enabled")
    public String updateUserEnabled(@PathVariable Long id,
                                    @RequestParam boolean enabled,
                                    HttpSession session,
                                    RedirectAttributes redirectAttributes) {
        String redirect = requireAdmin(session);
        if (redirect != null) {
            return redirect;
        }
        userService.setUserEnabled(id, enabled);
        redirectAttributes.addFlashAttribute("success", "User account updated.");
        return "redirect:/admin/users";
    }

    private String requireAdmin(HttpSession session) {
        CurrentUserDto currentUser = (CurrentUserDto) session.getAttribute("currentUser");
        if (currentUser == null) {
            return "redirect:/login";
        }
        if (!currentUser.isAdmin()) {
            return "redirect:/products";
        }
        return null;
    }
}
