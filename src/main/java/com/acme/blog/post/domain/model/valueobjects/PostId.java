package com.acme.blog.post.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

/**
 * PostId Value Object for embedding in other entities
 * <p>
 *     Value object for post id that can be embedded in other entities.
 * </p>
 * @param value The value of the post id.
 */
@Embeddable
public record PostId(@jakarta.validation.constraints.NotNull Long value) {
    /**
     * Default constructor
     */
    public PostId() {
        this(0L);
    }

    /**
     * Constructor with validation
     * @param value Post ID value
     */
    public PostId {
        if (value == null) {
            throw new IllegalArgumentException("Post id cannot be null");
        }
        if (value < 0) {
            throw new IllegalArgumentException("Post id cannot be negative");
        }
    }
}