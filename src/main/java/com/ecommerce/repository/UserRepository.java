package com.ecommerce.repository;

import com.ecommerce.entity.User;

public interface UserRepository extends GenericRepository<User, Long> {

    User findByEmail(String email);
}
