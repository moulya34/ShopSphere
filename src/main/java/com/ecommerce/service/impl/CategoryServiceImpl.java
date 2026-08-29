package com.ecommerce.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dto.CategoryDto;
import com.ecommerce.entity.Category;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.exception.ValidationException;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.service.CategoryService;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Autowired
    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> findAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Category findById(Long id) {
        Category category = categoryRepository.findById(id);
        if (category == null) {
            throw new ResourceNotFoundException("Category not found.");
        }
        return category;
    }

    @Override
    public Category saveCategory(CategoryDto categoryDto) {
        validate(categoryDto);
        Category duplicate = categoryRepository.findByName(categoryDto.getName().trim());
        if (duplicate != null && (categoryDto.getId() == null || !duplicate.getId().equals(categoryDto.getId()))) {
            throw new ValidationException("A category with this name already exists.");
        }

        Category category = categoryDto.getId() == null ? new Category() : findById(categoryDto.getId());
        category.setName(categoryDto.getName().trim());
        category.setDescription(categoryDto.getDescription());
        if (category.getId() == null) {
            categoryRepository.save(category);
        } else {
            categoryRepository.update(category);
        }
        return category;
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = findById(id);
        categoryRepository.delete(category);
    }

    private void validate(CategoryDto categoryDto) {
        if (categoryDto == null || categoryDto.getName() == null || categoryDto.getName().trim().isEmpty()) {
            throw new ValidationException("Category name is required.");
        }
    }
}
