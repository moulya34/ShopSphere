package com.ecommerce.repository.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ecommerce.entity.Role;
import com.ecommerce.repository.RoleRepository;

@Repository
public class RoleRepositoryImpl extends AbstractHibernateRepository<Role, Long> implements RoleRepository {

    public RoleRepositoryImpl() {
        super(Role.class);
    }

    @Override
    public Role findByName(String name) {
        List<Role> roles = currentSession()
                .createQuery("from Role r where r.name = :name", Role.class)
                .setParameter("name", name)
                .getResultList();
        return roles.isEmpty() ? null : roles.get(0);
    }
}
