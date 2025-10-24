package com.acme.blog.post.domain.model.valueobjects;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Content Value Object
 * <p>
 *     Value object for post content.
 * </p>
 */
@Embeddable
public record Content(@NotBlank @Size(max = 10000) String value) {
    /**
     * Default constructor
     */
    public Content() {
        this(null);
    }

    /**
     * Constructor with validation
     * @param value Content value
     */
    public Content {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Content must not be null or blank");
        }
        if (value.length() > 10000) {
            throw new IllegalArgumentException("Content must not exceed 10000 characters");
        }
    }
}
