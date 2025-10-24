package com.acme.blog.post.interfaces.rest.resources;

import com.acme.blog.post.domain.model.valueobjects.PostStatus;

import java.time.Instant;
import java.util.List;

/**
 * Post Resource
 * <p>
 *     REST resource for Post entity.
 * </p>
 */
public record PostResource(
        Long id,
        String title,
        String content,
        Long authorId,
        PostStatus status,
        Instant createdAt,
        Instant updatedAt,
        List<CommentResource> comments
) {
}
