package com.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.ecommerce.service.CategoryService;
import com.ecommerce.service.ProductService;

@Configuration
@Import(HibernateConfig.class)
@ComponentScan(basePackages = {
        "com.ecommerce.repository",
        "com.ecommerce.service"
})
public class RootConfig {

    @Bean
    public DataInitializer dataInitializer(CategoryService categoryService, ProductService productService) {
        return new DataInitializer(categoryService, productService);
    }
}
