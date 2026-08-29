package com.ecommerce.service;

import java.util.List;

import com.ecommerce.dto.ProductDto;
import com.ecommerce.entity.Product;

public interface ProductService {

    List<Product> findAllProducts();

    List<Product> findActiveProducts();

    List<Product> findActiveProductsByCategory(Long categoryId);

    Product findById(Long id);

    Product saveProduct(ProductDto productDto);

    Product updateProduct(Long id, ProductDto productDto);

    void deleteProduct(Long id);

    ProductDto toDto(Product product);
}
