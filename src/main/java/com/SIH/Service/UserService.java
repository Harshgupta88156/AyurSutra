package com.SIH.Service;

import com.SIH.Entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<User> findById(Long id);

    List<User> findAll();

    User assignRole(Long userId, String roleName);

    /** Added for JWT-based authentication */
    Optional<User> findByUsername(String username);
}
