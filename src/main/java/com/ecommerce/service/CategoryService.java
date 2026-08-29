package com.ecommerce.service;

import java.util.List;

import com.ecommerce.dto.CategoryDto;
import com.ecommerce.entity.Category;

public interface CategoryService {

    List<Category> findAllCategories();

    Category findById(Long id);

    Category saveCategory(CategoryDto categoryDto);

    void deleteCategory(Long id);
}
