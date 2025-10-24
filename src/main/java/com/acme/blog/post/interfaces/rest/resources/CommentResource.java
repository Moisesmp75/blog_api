package com.acme.blog.post.interfaces.rest.resources;

import java.time.Instant;

/**
 * Comment Resource
 * <p>
 *     REST resource for Comment entity.
 * </p>
 */
public record CommentResource(
        Long id,
        Long postId,
        Long authorId,
        String authorName,
        String content,
        Instant createdAt,
        Instant updatedAt
) {
}
