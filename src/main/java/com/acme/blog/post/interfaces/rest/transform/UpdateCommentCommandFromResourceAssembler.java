package com.acme.blog.post.interfaces.rest.transform;

import com.acme.blog.post.domain.model.commands.UpdateCommentCommand;
import com.acme.blog.post.domain.model.valueobjects.CommentContent;
import com.acme.blog.post.domain.model.valueobjects.CommentId;
import com.acme.blog.post.interfaces.rest.resources.UpdateCommentResource;

/**
 * Update Comment Command From Resource Assembler
 * <p>
 *     Mapper for converting UpdateCommentResource to UpdateCommentCommand.
 * </p>
 */
public class UpdateCommentCommandFromResourceAssembler {
    
    /**
     * Convert UpdateCommentResource to UpdateCommentCommand
     * @param resource UpdateCommentResource
     * @param commentId Comment ID
     * @return UpdateCommentCommand
     */
    public static UpdateCommentCommand toCommandFromResource(UpdateCommentResource resource, Long commentId) {
        return new UpdateCommentCommand(
            new CommentId(commentId),
            new CommentContent(resource.content())
        );
    }
}
