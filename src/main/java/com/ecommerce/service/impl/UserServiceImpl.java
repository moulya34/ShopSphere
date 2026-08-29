package com.ecommerce.service.impl;

import java.util.List;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dto.CurrentUserDto;
import com.ecommerce.dto.LoginDto;
import com.ecommerce.dto.RegistrationDto;
import com.ecommerce.entity.Cart;
import com.ecommerce.entity.Role;
import com.ecommerce.entity.User;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.exception.ValidationException;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.RoleRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private static final String ROLE_USER = "ROLE_USER";
    private static final String ROLE_ADMIN = "ROLE_ADMIN";
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$", Pattern.CASE_INSENSITIVE);

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CartRepository cartRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           CartRepository cartRepository,
                           BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.cartRepository = cartRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User register(RegistrationDto registrationDto) {
        validateRegistration(registrationDto);
        String normalizedEmail = registrationDto.getEmail().trim().toLowerCase();
        if (userRepository.findByEmail(normalizedEmail) != null) {
            throw new ValidationException("An account already exists for this email address.");
        }

        Role userRole = roleRepository.findByName(ROLE_USER);
        if (userRole == null) {
            userRole = new Role(ROLE_USER);
            roleRepository.save(userRole);
        }

        User user = new User();
        user.setFullName(registrationDto.getFullName().trim());
        user.setEmail(normalizedEmail);
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        user.getRoles().add(userRole);
        userRepository.save(user);

        Cart cart = new Cart();
        cart.setUser(user);
        cartRepository.save(cart);
        user.setCart(cart);
        return user;
    }

    @Override
    @Transactional(readOnly = true)
    public User authenticate(LoginDto loginDto) {
        if (loginDto == null || isBlank(loginDto.getEmail()) || isBlank(loginDto.getPassword())) {
            throw new ValidationException("Email and password are required.");
        }
        User user = userRepository.findByEmail(loginDto.getEmail().trim().toLowerCase());
        if (user == null || !passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new ValidationException("Invalid email or password.");
        }
        if (!user.isEnabled()) {
            throw new ValidationException("This account is disabled. Please contact support.");
        }
        return user;
    }

    @Override
    public CurrentUserDto toCurrentUser(User user) {
        return new CurrentUserDto(user.getId(), user.getFullName(), user.getEmail(), user.hasRole(ROLE_ADMIN));
    }

    @Override
    @Transactional(readOnly = true)
    public User findById(Long id) {
        User user = userRepository.findById(id);
        if (user == null) {
            throw new ResourceNotFoundException("User not found.");
        }
        return user;
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public void setUserEnabled(Long userId, boolean enabled) {
        User user = findById(userId);
        user.setEnabled(enabled);
        userRepository.update(user);
    }

    private void validateRegistration(RegistrationDto dto) {
        if (dto == null) {
            throw new ValidationException("Registration information is required.");
        }
        if (isBlank(dto.getFullName())) {
            throw new ValidationException("Full name is required.");
        }
        if (isBlank(dto.getEmail()) || !EMAIL_PATTERN.matcher(dto.getEmail().trim()).matches()) {
            throw new ValidationException("A valid email address is required.");
        }
        if (isBlank(dto.getPassword()) || dto.getPassword().length() < 6) {
            throw new ValidationException("Password must be at least 6 characters long.");
        }
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new ValidationException("Password confirmation does not match.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
