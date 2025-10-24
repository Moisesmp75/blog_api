package com.acme.blog.profiles.domain.model.valueobjects;

/**
 * UserId
 * <p>
 *     Value object for user id.
 * </p>
 * @param value The value of the user id.
 */
public record UserId(Long userId) {
    public UserId {
        if (userId < 0) {
            throw new IllegalArgumentException("User userId cannot be negative");
        }
    }

    public UserId() { this(0L); }
}
