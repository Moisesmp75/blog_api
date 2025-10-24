package com.acme.blog.post.domain.model.aggregates;

import com.acme.blog.post.domain.model.valueobjects.AuthorId;
import com.acme.blog.post.domain.model.valueobjects.Content;
import com.acme.blog.post.domain.model.valueobjects.PostStatus;
import com.acme.blog.post.domain.model.valueobjects.Title;
import com.acme.blog.post.domain.model.entities.Comment;
import com.acme.blog.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Post Aggregate Root
 * <p>
 *     Represents a blog post with its content, author, and status.
 * </p>
 */
@Entity
@Getter
@Setter
public class Post extends AuditableAbstractAggregateRoot<Post> {

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "title"))
    })
    private Title title;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "content"))
    })
    private Content content;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "author_id"))
    })
    private AuthorId authorId;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PostStatus status;

    @OneToMany(mappedBy = "postId", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<Comment> comments;

    /**
     * Default constructor
     */
    public Post() {
        this.comments = new ArrayList<>();
        this.status = PostStatus.DRAFT;
    }

    /**
     * Constructor with title, content, and author
     * @param title Post title
     * @param content Post content
     * @param authorId Author ID
     */
    public Post(Title title, Content content, AuthorId authorId) {
        this();
        this.title = title;
        this.content = content;
        this.authorId = authorId;
    }

    /**
     * Publish the post
     */
    public void publish() {
        this.status = PostStatus.PUBLISHED;
    }

    /**
     * Archive the post
     */
    public void archive() {
        this.status = PostStatus.ARCHIVED;
    }

    /**
     * Update post content
     * @param title New title
     * @param content New content
     */
    public void updateContent(Title title, Content content) {
        this.title = title;
        this.content = content;
    }

    /**
     * Add a comment to the post
     * @param comment Comment to add
     */
    public void addComment(Comment comment) {
        this.comments.add(comment);
    }

    /**
     * Remove a comment from the post
     * @param comment Comment to remove
     */
    public void removeComment(Comment comment) {
        this.comments.remove(comment);
    }

    /**
     * Check if post is published
     * @return true if published
     */
    public boolean isPublished() {
        return PostStatus.PUBLISHED.equals(this.status);
    }

    /**
     * Check if post is draft
     * @return true if draft
     */
    public boolean isDraft() {
        return PostStatus.DRAFT.equals(this.status);
    }

    /**
     * Check if post is archived
     * @return true if archived
     */
    public boolean isArchived() {
        return PostStatus.ARCHIVED.equals(this.status);
    }
}
