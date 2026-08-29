package com.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.service.CategoryService;
import com.ecommerce.service.ProductService;

@Controller
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @Autowired
    public ProductController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @GetMapping("/products")
    public String listProducts(@RequestParam(value = "categoryId", required = false) Long categoryId, Model model) {
        model.addAttribute("categories", categoryService.findAllCategories());
        model.addAttribute("selectedCategoryId", categoryId);
        if (categoryId == null) {
            model.addAttribute("products", productService.findActiveProducts());
        } else {
            model.addAttribute("products", productService.findActiveProductsByCategory(categoryId));
            model.addAttribute("selectedCategory", categoryService.findById(categoryId));
        }
        return "product/list";
    }

    @GetMapping("/products/{id}")
    public String productDetails(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findById(id));
        return "product/details";
    }
}
