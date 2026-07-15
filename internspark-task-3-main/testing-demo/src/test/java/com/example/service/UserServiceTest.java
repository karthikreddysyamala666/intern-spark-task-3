package com.example.service;

import com.example.model.User;
import com.example.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    // 1. We MOCK the database connection so we don't need a real database to test
    @Mock
    private UserRepository userRepository;

    // 2. We INJECT that fake database into our real Service
    @InjectMocks
    private UserService userService;

    @Test
    @DisplayName("Should return user when user exists")
    void testGetUserById_Success() {
        // Arrange: Tell the fake database what to return
        Long userId = 1L;
        User expectedUser = new User(userId, "John Doe");
        when(userRepository.findById(userId)).thenReturn(Optional.of(expectedUser));

        // Act: Call our actual service
        User actualUser = userService.getUserById(userId);

        // Assert: Check if the service did the right thing
        assertNotNull(actualUser);
        assertEquals("John Doe", actualUser.getName());
        verify(userRepository, times(1)).findById(userId);
    }

    @Test
    @DisplayName("Should throw exception and log warning when user does not exist")
    void testGetUserById_NotFound() {
        // Arrange: Tell the fake database to return absolutely nothing
        Long userId = 99L;
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // Act & Assert: Verify that our service panics and throws the right exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.getUserById(userId);
        });

        assertEquals("User not found", exception.getMessage());
        verify(userRepository, times(1)).findById(userId);
    }
}