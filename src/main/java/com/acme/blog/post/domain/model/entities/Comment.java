package com.acme.blog.post.domain.model.entities;

import com.acme.blog.post.domain.model.valueobjects.AuthorId;
import com.acme.blog.post.domain.model.valueobjects.CommentId;
import com.acme.blog.post.domain.model.valueobjects.CommentContent;
import com.acme.blog.shared.domain.model.entities.AuditableModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Comment Entity
 * <p>
 *     Represents a comment on a post.
 * </p>
 */
@Entity
@Getter
@Setter
public class Comment extends AuditableModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "comment_id"))
    })
    private CommentId commentId;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "post_id"))
    })
    private com.acme.blog.post.domain.model.valueobjects.PostId postId;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "author_id"))
    })
    private AuthorId authorId;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "content"))
    })
    private CommentContent content;

    @Transient
    private String authorFullName;
    public void setAuthorFullName(String authorFullName) {
        this.authorFullName = authorFullName;
    }
    /**
     * Default constructor
     */
    public Comment() {}

    /**
     * Constructor with all fields
     * @param commentId Comment ID
     * @param postId Post ID
     * @param authorId Author ID
     * @param content Comment content
     */
    public Comment(CommentId commentId, com.acme.blog.post.domain.model.valueobjects.PostId postId, AuthorId authorId, CommentContent content) {
        this.commentId = commentId;
        this.postId = postId;
        this.authorId = authorId;
        this.content = content;
    }

    /**
     * Update comment content
     * @param content New content
     */
    public void updateContent(CommentContent content) {
        this.content = content;
    }
}
