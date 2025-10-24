package com.acme.blog.post.domain.model.valueobjects;

/**
 * CommentId Value Object
 * <p>
 *     Value object for comment id.
 * </p>
 * @param value The value of the comment id.
 */
public record CommentId(Long value) {
    public CommentId {
        if (value < 0) {
            throw new IllegalArgumentException("Comment id cannot be negative");
        }
    }

    public CommentId() { this(0L); }
}
