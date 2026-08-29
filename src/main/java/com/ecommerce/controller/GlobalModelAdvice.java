package com.ecommerce.controller;

import java.util.Collections;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.ecommerce.dto.CurrentUserDto;
import com.ecommerce.entity.Category;
import com.ecommerce.service.CategoryService;

@ControllerAdvice
public class GlobalModelAdvice {

    private final CategoryService categoryService;

    @Autowired
    public GlobalModelAdvice(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @ModelAttribute("currentUser")
    public CurrentUserDto currentUser(HttpSession session) {
        return (CurrentUserDto) session.getAttribute("currentUser");
    }

    @ModelAttribute("navCategories")
    public List<Category> navCategories() {
        try {
            return categoryService.findAllCategories();
        } catch (RuntimeException ex) {
            return Collections.emptyList();
        }
    }
}
