package com.acme.blog.post.domain.model.commands;

import com.acme.blog.post.domain.model.valueobjects.PostId;

/**
 * Command to delete a post.
 * <p>
 *     This command is used to delete a blog post.
 * </p>
 */
public record DeletePostCommand(PostId postId) {
}
