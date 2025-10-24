package com.acme.blog.post.domain.model.commands;

import com.acme.blog.post.domain.model.valueobjects.AuthorId;
import com.acme.blog.post.domain.model.valueobjects.CommentContent;
import com.acme.blog.post.domain.model.valueobjects.PostId;

/**
 * Command to create a new comment on a post.
 * <p>
 *     This command is used to add a comment to a blog post.
 * </p>
 */
public record CreateCommentCommand(
        PostId postId,
        AuthorId authorId,
        CommentContent content
) {
}
