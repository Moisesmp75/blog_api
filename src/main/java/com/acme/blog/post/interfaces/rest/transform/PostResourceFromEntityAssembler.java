package com.acme.blog.post.interfaces.rest.transform;

import com.acme.blog.post.domain.model.aggregates.Post;
import com.acme.blog.post.interfaces.rest.resources.CommentResource;
import com.acme.blog.post.interfaces.rest.resources.PostResource;

import java.util.List;

/**
 * Post Resource From Entity Assembler
 * <p>
 *     Mapper for converting Post entity to PostResource.
 * </p>
 */
public class PostResourceFromEntityAssembler {
    
    /**
     * Convert Post entity to PostResource
     * @param post Post entity
     * @return PostResource
     */
    public static PostResource toResourceFromEntity(Post post) {
        var commentResources = post.getComments() != null 
            ? post.getComments().stream()
                .map(CommentResourceFromEntityAssembler::toResourceFromEntity)
                .toList()
            : List.<CommentResource>of();
            
        return new PostResource(
            post.getId(),
            post.getTitle().value(),
            post.getContent().value(),
            post.getAuthorId().value(),
            post.getStatus(),
            post.getCreatedAt().toInstant(),
            post.getUpdatedAt().toInstant(),
            commentResources
        );
    }
}
