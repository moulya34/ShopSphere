package com.ecommerce.repository.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ecommerce.entity.User;
import com.ecommerce.repository.UserRepository;

@Repository
public class UserRepositoryImpl extends AbstractHibernateRepository<User, Long> implements UserRepository {

    public UserRepositoryImpl() {
        super(User.class);
    }

    @Override
    public List<User> findAll() {
        return currentSession()
                .createQuery("select distinct u from AppUser u left join fetch u.roles order by u.fullName", User.class)
                .getResultList();
    }

    @Override
    public User findByEmail(String email) {
        List<User> users = currentSession()
                .createQuery("select distinct u from AppUser u left join fetch u.roles where lower(u.email) = :email", User.class)
                .setParameter("email", email.toLowerCase())
                .getResultList();
        return users.isEmpty() ? null : users.get(0);
    }
}
