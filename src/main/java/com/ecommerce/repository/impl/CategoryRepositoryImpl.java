package com.ecommerce.repository.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ecommerce.entity.Category;
import com.ecommerce.repository.CategoryRepository;

@Repository
public class CategoryRepositoryImpl extends AbstractHibernateRepository<Category, Long> implements CategoryRepository {

    public CategoryRepositoryImpl() {
        super(Category.class);
    }

    @Override
    public Category findByName(String name) {
        List<Category> categories = currentSession()
                .createQuery("from Category c where lower(c.name) = :name", Category.class)
                .setParameter("name", name.toLowerCase())
                .getResultList();
        return categories.isEmpty() ? null : categories.get(0);
    }
}
