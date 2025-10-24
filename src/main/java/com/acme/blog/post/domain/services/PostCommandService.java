package com.acme.blog.post.domain.services;

import com.acme.blog.post.domain.model.aggregates.Post;
import com.acme.blog.post.domain.model.entities.Comment;
import com.acme.blog.post.domain.model.commands.*;

import java.util.Optional;

/**
 * Post Command Service
 * <p>
 *     Interface for post command operations.
 * </p>
 */
public interface PostCommandService {
    
    /**
     * Handle create post command
     * @param command Create post command
     * @return Created post
     */
    Optional<Post> handle(CreatePostCommand command);
    
    /**
     * Handle update post command
     * @param command Update post command
     * @return Updated post
     */
    Optional<Post> handle(UpdatePostCommand command);
    
    /**
     * Handle publish post command
     * @param command Publish post command
     * @return Published post
     */
    Optional<Post> handle(PublishPostCommand command);
    
    /**
     * Handle archive post command
     * @param command Archive post command
     * @return Archived post
     */
    Optional<Post> handle(ArchivePostCommand command);
    
    /**
     * Handle delete post command
     * @param command Delete post command
     */
    void handle(DeletePostCommand command);
    
    /**
     * Handle create comment command
     * @param command Create comment command
     * @return Created comment
     */
    Optional<Comment> handle(CreateCommentCommand command);
    
    /**
     * Handle update comment command
     * @param command Update comment command
     * @return Updated comment
     */
    Optional<Comment> handle(UpdateCommentCommand command);
    
    /**
     * Handle delete comment command
     * @param command Delete comment command
     */
    void handle(DeleteCommentCommand command);
}
