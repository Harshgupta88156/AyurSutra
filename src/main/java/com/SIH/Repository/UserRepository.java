package com.SIH.Repository;

import com.SIH.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // to find a user by username (already present)
    Optional<User> findByUsername(String username);

    // to check if a username already exists (needed in AuthController.register)
    boolean existsByUsername(String username);
}
