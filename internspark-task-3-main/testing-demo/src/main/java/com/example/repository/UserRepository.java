package com.example.repository;

import com.example.model.User;
import java.util.Optional;

public interface UserRepository {
    // Finds a user by their ID number
    Optional<User> findById(Long id);
    
    // Saves a user to the database
    User save(User user);
}