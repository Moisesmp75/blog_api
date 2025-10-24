package com.acme.blog.post.domain.model.commands;

import com.acme.blog.post.domain.model.valueobjects.PostId;

/**
 * Command to archive a post.
 * <p>
 *     This command is used to archive a published post.
 * </p>
 */
public record ArchivePostCommand(PostId postId) {
}
