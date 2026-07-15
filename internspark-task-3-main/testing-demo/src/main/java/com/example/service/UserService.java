package com.example.service;

import com.example.model.User;
import com.example.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class UserService {

    // This is our Logger! It will use the settings from logback.xml
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserById(Long id) {
        logger.info("Attempting to fetch user with ID: {}", id);
        
        Optional<User> userOpt = userRepository.findById(id);
        
        if (userOpt.isEmpty()) {
            logger.warn("User with ID: {} not found in the database.", id);
            throw new IllegalArgumentException("User not found");
        }

        logger.debug("Successfully retrieved user details for ID: {}", id);
        return userOpt.get();
    }
}