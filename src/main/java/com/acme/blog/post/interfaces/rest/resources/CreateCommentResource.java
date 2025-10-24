package com.acme.blog.post.interfaces.rest.resources;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Create Comment Resource
 * <p>
 *     REST resource for creating a new comment.
 * </p>
 */
public record CreateCommentResource(
        @NotBlank(message = "Content is required")
        @Size(max = 1000, message = "Content must not exceed 1000 characters")
        String content
) {
}
