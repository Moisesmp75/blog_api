package com.acme.blog.post.interfaces.rest.transform;

import com.acme.blog.post.domain.model.commands.CreatePostCommand;
import com.acme.blog.post.domain.model.valueobjects.AuthorId;
import com.acme.blog.post.domain.model.valueobjects.Content;
import com.acme.blog.post.domain.model.valueobjects.Title;
import com.acme.blog.post.interfaces.rest.resources.CreatePostResource;

/**
 * Create Post Command From Resource Assembler
 * <p>
 *     Mapper for converting CreatePostResource to CreatePostCommand.
 * </p>
 */
public class CreatePostCommandFromResourceAssembler {
    
    /**
     * Convert CreatePostResource to CreatePostCommand
     * @param resource CreatePostResource
     * @param authorId Author ID
     * @return CreatePostCommand
     */
    public static CreatePostCommand toCommandFromResource(CreatePostResource resource, Long authorId) {
        return new CreatePostCommand(
            new Title(resource.title()),
            new Content(resource.content()),
            new AuthorId(authorId)
        );
    }
}
