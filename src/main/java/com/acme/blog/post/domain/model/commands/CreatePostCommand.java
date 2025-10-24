package com.acme.blog.post.domain.model.commands;

import com.acme.blog.post.domain.model.valueobjects.AuthorId;
import com.acme.blog.post.domain.model.valueobjects.Content;
import com.acme.blog.post.domain.model.valueobjects.Title;

/**
 * Command to create a new post.
 * <p>
 *     This command is used to create a new blog post.
 * </p>
 */
public record CreatePostCommand(
        Title title,
        Content content,
        AuthorId authorId
) {
}
