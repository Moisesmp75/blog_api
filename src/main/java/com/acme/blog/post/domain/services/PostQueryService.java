package com.acme.blog.post.domain.services;

import com.acme.blog.post.domain.model.aggregates.Post;
import com.acme.blog.post.domain.model.entities.Comment;
import com.acme.blog.post.domain.model.queries.*;

import java.util.List;
import java.util.Optional;

/**
 * Post Query Service
 * <p>
 *     Interface for post query operations.
 * </p>
 */
public interface PostQueryService {
    
    /**
     * Handle get all posts query
     * @param query Get all posts query
     * @return List of posts
     */
    List<Post> handle(GetAllPostsQuery query);
    
    /**
     * Handle get post by id query
     * @param query Get post by id query
     * @return Post if found
     */
    Optional<Post> handle(GetPostByIdQuery query);
    
    /**
     * Handle get posts by author query
     * @param query Get posts by author query
     * @return List of posts by author
     */
    List<Post> handle(GetPostsByAuthorQuery query);
    
    /**
     * Handle get published posts query
     * @param query Get published posts query
     * @return List of published posts
     */
    List<Post> handle(GetPublishedPostsQuery query);
    
    /**
     * Handle get comments by post query
     * @param query Get comments by post query
     * @return List of comments for the post
     */
    List<Comment> handle(GetCommentsByPostQuery query);
    
    /**
     * Handle get comment by id query
     * @param query Get comment by id query
     * @return Comment if found
     */
    Optional<Comment> handle(GetCommentByIdQuery query);
}
