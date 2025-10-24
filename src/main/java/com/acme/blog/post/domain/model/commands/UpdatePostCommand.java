package com.acme.blog.post.domain.model.commands;

import com.acme.blog.post.domain.model.valueobjects.Content;
import com.acme.blog.post.domain.model.valueobjects.PostId;
import com.acme.blog.post.domain.model.valueobjects.Title;

/**
 * Command to update an existing post.
 * <p>
 *     This command is used to update the content of an existing blog post.
 * </p>
 */
public record UpdatePostCommand(
        PostId postId,
        Title title,
        Content content
) {
}
