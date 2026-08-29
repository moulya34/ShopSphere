package com.ecommerce.repository;

import java.util.List;

import com.ecommerce.entity.Product;

public interface ProductRepository extends GenericRepository<Product, Long> {

    List<Product> findActiveProducts();

    List<Product> findActiveProductsByCategory(Long categoryId);
}
