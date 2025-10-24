package com.acme.blog.post.domain.model.valueobjects;

/**
 * AuthorId Value Object
 * <p>
 *     Value object for author id (references User from IAM module).
 * </p>
 * @param value The value of the author id.
 */
public record AuthorId(Long value) {
    public AuthorId {
        if (value < 0) {
            throw new IllegalArgumentException("Author id cannot be negative");
        }
    }

    public AuthorId() { this(0L); }
}
