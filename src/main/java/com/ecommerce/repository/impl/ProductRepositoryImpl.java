package com.ecommerce.repository.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ecommerce.entity.Product;
import com.ecommerce.repository.ProductRepository;

@Repository
public class ProductRepositoryImpl extends AbstractHibernateRepository<Product, Long> implements ProductRepository {

    public ProductRepositoryImpl() {
        super(Product.class);
    }

    @Override
    public List<Product> findAll() {
        return currentSession()
                .createQuery("select distinct p from Product p join fetch p.category left join fetch p.images order by p.name", Product.class)
                .getResultList();
    }

    @Override
    public Product findById(Long id) {
        List<Product> products = currentSession()
                .createQuery("select distinct p from Product p join fetch p.category left join fetch p.images where p.id = :id", Product.class)
                .setParameter("id", id)
                .getResultList();
        return products.isEmpty() ? null : products.get(0);
    }

    @Override
    public List<Product> findActiveProducts() {
        return currentSession()
                .createQuery("select distinct p from Product p join fetch p.category left join fetch p.images where p.active = true order by p.name", Product.class)
                .getResultList();
    }

    @Override
    public List<Product> findActiveProductsByCategory(Long categoryId) {
        return currentSession()
                .createQuery("select distinct p from Product p join fetch p.category c left join fetch p.images where p.active = true and c.id = :categoryId order by p.name", Product.class)
                .setParameter("categoryId", categoryId)
                .getResultList();
    }
}
