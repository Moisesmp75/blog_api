package com.acme.blog.profiles.domain.exceptions;

/**
 * Exception thrown when a profile already exists for a user.
 */
public class ProfileAlreadyExistsException extends RuntimeException {
    /**
     * Constructor
     * @param userId The ID of the user
     */
    public ProfileAlreadyExistsException(Long userId) {
        super("Profile already exists for user with ID: " + userId);
    }
}
