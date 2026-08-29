package com.ecommerce.repository.impl;

import java.io.Serializable;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.ecommerce.repository.GenericRepository;

public abstract class AbstractHibernateRepository<T, ID extends Serializable> implements GenericRepository<T, ID> {

    private final Class<T> entityClass;

    @Autowired
    private SessionFactory sessionFactory;

    protected AbstractHibernateRepository(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    protected Session currentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public T findById(ID id) {
        return currentSession().get(entityClass, id);
    }

    @Override
    public List<T> findAll() {
        return currentSession()
                .createQuery("from " + entityClass.getSimpleName(), entityClass)
                .getResultList();
    }

    @SuppressWarnings("unchecked")
    @Override
    public ID save(T entity) {
        return (ID) currentSession().save(entity);
    }

    @Override
    public void update(T entity) {
        currentSession().saveOrUpdate(entity);
    }

    @Override
    public void delete(T entity) {
        currentSession().delete(entity);
    }
}
