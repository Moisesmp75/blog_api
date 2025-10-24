package com.acme.blog.post.interfaces.rest.transform;

import com.acme.blog.post.domain.model.entities.Comment;
import com.acme.blog.post.interfaces.rest.resources.CommentResource;

/**
 * Comment Resource From Entity Assembler
 * <p>
 *     Mapper for converting Comment entity to CommentResource.
 * </p>
 */
public class CommentResourceFromEntityAssembler {
    
    /**
     * Convert Comment entity to CommentResource
     * @param comment Comment entity
     * @return CommentResource
     */
    public static CommentResource toResourceFromEntity(Comment comment) {
        return new CommentResource(
            comment.getId(),
            comment.getPostId().value(),
            comment.getAuthorId().value(),
            comment.getAuthorFullName(),
            comment.getContent().value(),
            comment.getCreatedAt().toInstant(),
            comment.getUpdatedAt().toInstant()
        );
    }
}
