package com.ecommerce.repository;

import com.ecommerce.entity.Role;

public interface RoleRepository extends GenericRepository<Role, Long> {

    Role findByName(String name);
}
