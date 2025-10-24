package com.acme.blog.post.interfaces.rest.transform;

import com.acme.blog.post.domain.model.commands.CreateCommentCommand;
import com.acme.blog.post.domain.model.valueobjects.AuthorId;
import com.acme.blog.post.domain.model.valueobjects.CommentContent;
import com.acme.blog.post.domain.model.valueobjects.PostId;
import com.acme.blog.post.interfaces.rest.resources.CreateCommentResource;

/**
 * Create Comment Command From Resource Assembler
 * <p>
 *     Mapper for converting CreateCommentResource to CreateCommentCommand.
 * </p>
 */
public class CreateCommentCommandFromResourceAssembler {
    
    /**
     * Convert CreateCommentResource to CreateCommentCommand
     * @param resource CreateCommentResource
     * @param postId Post ID
     * @param authorId Author ID
     * @return CreateCommentCommand
     */
    public static CreateCommentCommand toCommandFromResource(CreateCommentResource resource, Long postId, Long authorId) {
        return new CreateCommentCommand(
            new PostId(postId),
            new AuthorId(authorId),
            new CommentContent(resource.content())
        );
    }
}
