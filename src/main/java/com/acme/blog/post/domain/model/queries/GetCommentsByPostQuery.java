package com.acme.blog.post.domain.model.queries;

import com.acme.blog.post.domain.model.valueobjects.PostId;

/**
 * Query to get comments by post.
 * <p>
 *     This query is used to retrieve all comments for a specific post.
 * </p>
 */
public record GetCommentsByPostQuery(PostId postId) {
}
