package com.ecommerce.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dto.ProductDto;
import com.ecommerce.entity.Category;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.ProductImage;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.exception.ValidationException;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.ProductService;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findActiveProducts() {
        return productRepository.findActiveProducts();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findActiveProductsByCategory(Long categoryId) {
        return productRepository.findActiveProductsByCategory(categoryId);
    }

    @Override
    @Transactional(readOnly = true)
    public Product findById(Long id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            throw new ResourceNotFoundException("Product not found.");
        }
        return product;
    }

    @Override
    public Product saveProduct(ProductDto productDto) {
        validate(productDto);
        Product product = new Product();
        applyDto(product, productDto);
        productRepository.save(product);
        return product;
    }

    @Override
    public Product updateProduct(Long id, ProductDto productDto) {
        validate(productDto);
        Product product = findById(id);
        applyDto(product, productDto);
        productRepository.update(product);
        return product;
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = findById(id);
        product.setActive(false);
        productRepository.update(product);
    }

    @Override
    public ProductDto toDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setStockQuantity(product.getStockQuantity());
        dto.setImageUrl(product.getImageUrl());
        dto.setImageUrls(toImageUrls(product));
        dto.setActive(product.isActive());
        dto.setCategoryId(product.getCategory() == null ? null : product.getCategory().getId());
        return dto;
    }

    private void applyDto(Product product, ProductDto dto) {
        Category category = categoryRepository.findById(dto.getCategoryId());
        if (category == null) {
            throw new ValidationException("Selected category does not exist.");
        }
        product.setName(dto.getName().trim());
        product.setDescription(dto.getDescription().trim());
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());
        product.setActive(dto.isActive());
        product.setCategory(category);

        List<String> imageUrls = cleanImageUrls(dto.getImageUrls());
        String primaryImageUrl = cleanImageUrl(dto.getImageUrl());
        if (isBlank(primaryImageUrl) && !imageUrls.isEmpty()) {
            primaryImageUrl = imageUrls.get(0);
        }
        product.setImageUrl(primaryImageUrl);

        product.clearImages();
        if (imageUrls.isEmpty() && !isBlank(primaryImageUrl)) {
            imageUrls.add(primaryImageUrl);
        }
        int index = 0;
        for (String imageUrl : imageUrls) {
            product.addImage(new ProductImage(imageUrl, viewLabel(index), index));
            index++;
        }
    }

    private List<String> toImageUrls(Product product) {
        List<String> imageUrls = new ArrayList<String>();
        if (product.getImages() != null) {
            for (ProductImage image : product.getImages()) {
                String imageUrl = cleanImageUrl(image.getImageUrl());
                if (!isBlank(imageUrl)) {
                    imageUrls.add(imageUrl);
                }
            }
        }
        if (imageUrls.isEmpty()) {
            String primaryImageUrl = cleanImageUrl(product.getImageUrl());
            if (!isBlank(primaryImageUrl)) {
                imageUrls.add(primaryImageUrl);
            }
        }
        return imageUrls;
    }

    private List<String> cleanImageUrls(List<String> candidates) {
        List<String> imageUrls = new ArrayList<String>();
        if (candidates == null) {
            return imageUrls;
        }
        for (String candidate : candidates) {
            String imageUrl = cleanImageUrl(candidate);
            if (!isBlank(imageUrl)) {
                imageUrls.add(imageUrl);
            }
        }
        return imageUrls;
    }

    private String cleanImageUrl(String imageUrl) {
        return isBlank(imageUrl) ? null : imageUrl.trim();
    }

    private String viewLabel(int index) {
        if (index == 0) {
            return "Front";
        }
        if (index == 1) {
            return "Back";
        }
        if (index == 2) {
            return "Side";
        }
        return "Detail " + (index + 1);
    }

    private void validate(ProductDto dto) {
        if (dto == null) {
            throw new ValidationException("Product information is required.");
        }
        if (isBlank(dto.getName())) {
            throw new ValidationException("Product name is required.");
        }
        if (isBlank(dto.getDescription())) {
            throw new ValidationException("Product description is required.");
        }
        if (dto.getPrice() == null || dto.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Product price must be greater than zero.");
        }
        if (dto.getStockQuantity() < 0) {
            throw new ValidationException("Stock quantity cannot be negative.");
        }
        if (dto.getCategoryId() == null) {
            throw new ValidationException("Category is required.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
