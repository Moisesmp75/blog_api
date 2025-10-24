package com.acme.blog.post.domain.model.commands;

import com.acme.blog.post.domain.model.valueobjects.PostId;

/**
 * Command to publish a post.
 * <p>
 *     This command is used to publish a draft post.
 * </p>
 */
public record PublishPostCommand(PostId postId) {
}
