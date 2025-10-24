package com.acme.blog.post.domain.model.valueobjects;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Title Value Object
 * <p>
 *     Value object for post title.
 * </p>
 */
@Embeddable
public record Title(@NotBlank @Size(max = 200) String value) {
    /**
     * Default constructor
     */
    public Title() {
        this(null);
    }

    /**
     * Constructor with validation
     * @param value Title value
     */
    public Title {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Title must not be null or blank");
        }
        if (value.length() > 200) {
            throw new IllegalArgumentException("Title must not exceed 200 characters");
        }
    }
}
