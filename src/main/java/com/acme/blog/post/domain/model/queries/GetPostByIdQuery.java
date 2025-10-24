package com.acme.blog.post.domain.model.queries;

import com.acme.blog.post.domain.model.valueobjects.PostId;

/**
 * Query to get a post by its ID.
 * <p>
 *     This query is used to retrieve a specific blog post by its ID.
 * </p>
 */
public record GetPostByIdQuery(PostId postId) {
}
