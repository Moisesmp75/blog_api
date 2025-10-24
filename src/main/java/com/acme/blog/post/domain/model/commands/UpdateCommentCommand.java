package com.acme.blog.post.domain.model.commands;

import com.acme.blog.post.domain.model.valueobjects.CommentContent;
import com.acme.blog.post.domain.model.valueobjects.CommentId;

/**
 * Command to update an existing comment.
 * <p>
 *     This command is used to update the content of an existing comment.
 * </p>
 */
public record UpdateCommentCommand(
        CommentId commentId,
        CommentContent content
) {
}
