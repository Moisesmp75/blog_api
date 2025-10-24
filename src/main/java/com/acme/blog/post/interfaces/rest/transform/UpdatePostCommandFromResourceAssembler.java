package com.acme.blog.post.interfaces.rest.transform;

import com.acme.blog.post.domain.model.commands.UpdatePostCommand;
import com.acme.blog.post.domain.model.valueobjects.Content;
import com.acme.blog.post.domain.model.valueobjects.PostId;
import com.acme.blog.post.domain.model.valueobjects.Title;
import com.acme.blog.post.interfaces.rest.resources.UpdatePostResource;

/**
 * Update Post Command From Resource Assembler
 * <p>
 *     Mapper for converting UpdatePostResource to UpdatePostCommand.
 * </p>
 */
public class UpdatePostCommandFromResourceAssembler {
    
    /**
     * Convert UpdatePostResource to UpdatePostCommand
     * @param resource UpdatePostResource
     * @param postId Post ID
     * @return UpdatePostCommand
     */
    public static UpdatePostCommand toCommandFromResource(UpdatePostResource resource, Long postId) {
        return new UpdatePostCommand(
            new PostId(postId),
            new Title(resource.title()),
            new Content(resource.content())
        );
    }
}
