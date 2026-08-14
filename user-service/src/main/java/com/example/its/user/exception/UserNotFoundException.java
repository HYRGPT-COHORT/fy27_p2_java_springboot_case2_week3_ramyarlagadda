package com.example.its.user.exception;

/**
 * Exception thrown when a requested user does not exist.
 */
public class UserNotFoundException extends RuntimeException {

    /**
     * Creates an exception for a user that could not be found.
     */
    public UserNotFoundException(Long userId) {
        super("User not found with id: " + userId);
    }
}
