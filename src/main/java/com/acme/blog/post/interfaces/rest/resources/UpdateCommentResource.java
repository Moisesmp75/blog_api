package com.acme.blog.post.interfaces.rest.resources;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Update Comment Resource
 * <p>
 *     REST resource for updating an existing comment.
 * </p>
 */
public record UpdateCommentResource(
        @NotBlank(message = "Content is required")
        @Size(max = 1000, message = "Content must not exceed 1000 characters")
        String content
) {
}
