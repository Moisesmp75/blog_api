package com.acme.blog.post.domain.model.queries;

import com.acme.blog.post.domain.model.valueobjects.CommentId;

/**
 * Query to get a comment by its ID.
 * <p>
 *     This query is used to retrieve a specific comment by its ID.
 * </p>
 */
public record GetCommentByIdQuery(CommentId commentId) {
}
