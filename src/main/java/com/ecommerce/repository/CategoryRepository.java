package com.ecommerce.repository;

import com.ecommerce.entity.Category;

public interface CategoryRepository extends GenericRepository<Category, Long> {

    Category findByName(String name);
}
