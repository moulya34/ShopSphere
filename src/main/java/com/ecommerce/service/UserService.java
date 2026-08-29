package com.ecommerce.service;

import java.util.List;

import com.ecommerce.dto.CurrentUserDto;
import com.ecommerce.dto.LoginDto;
import com.ecommerce.dto.RegistrationDto;
import com.ecommerce.entity.User;

public interface UserService {

    User register(RegistrationDto registrationDto);

    User authenticate(LoginDto loginDto);

    CurrentUserDto toCurrentUser(User user);

    User findById(Long id);

    List<User> findAllUsers();

    void setUserEnabled(Long userId, boolean enabled);
}
