package com.acme.blog.post.domain.model.commands;

import com.acme.blog.post.domain.model.valueobjects.CommentId;

/**
 * Command to delete a comment.
 * <p>
 *     This command is used to delete a comment from a post.
 * </p>
 */
public record DeleteCommentCommand(CommentId commentId) {
}
