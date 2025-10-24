package com.acme.blog.post.domain.model.queries;

import com.acme.blog.post.domain.model.valueobjects.AuthorId;

/**
 * Query to get posts by author.
 * <p>
 *     This query is used to retrieve all blog posts by a specific author.
 * </p>
 */
public record GetPostsByAuthorQuery(AuthorId authorId) {
}
