package com.acme.blog.post.domain.model.valueobjects;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * CommentContent Value Object
 * <p>
 *     Value object for comment content.
 * </p>
 */
@Embeddable
public record CommentContent(@NotBlank @Size(max = 1000) String value) {
    /**
     * Default constructor
     */
    public CommentContent() {
        this(null);
    }

    /**
     * Constructor with validation
     * @param value Comment content value
     */
    public CommentContent {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Comment content must not be null or blank");
        }
        if (value.length() > 1000) {
            throw new IllegalArgumentException("Comment content must not exceed 1000 characters");
        }
    }
}
