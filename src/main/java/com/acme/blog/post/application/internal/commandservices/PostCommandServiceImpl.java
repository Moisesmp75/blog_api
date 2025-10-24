package com.acme.blog.post.application.internal.commandservices;

import com.acme.blog.post.domain.model.aggregates.Post;
import com.acme.blog.post.domain.model.commands.*;
import com.acme.blog.post.domain.model.entities.Comment;
import com.acme.blog.post.domain.model.valueobjects.*;
import com.acme.blog.post.domain.services.PostCommandService;
import com.acme.blog.post.infrastructure.persistence.jpa.repositories.CommentRepository;
import com.acme.blog.post.infrastructure.persistence.jpa.repositories.PostRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Post Command Service Implementation
 * <p>
 *     Implementation of PostCommandService for handling post commands.
 * </p>
 */
@Service
public class PostCommandServiceImpl implements PostCommandService {
    
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    
    /**
     * Constructor
     * @param postRepository Post repository
     * @param commentRepository Comment repository
     */
    public PostCommandServiceImpl(PostRepository postRepository, CommentRepository commentRepository) {
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
    }
    
    @Override
    public Optional<Post> handle(CreatePostCommand command) {
        var post = new Post(command.title(), command.content(), command.authorId());
        postRepository.save(post);
        return Optional.of(post);
    }
    
    @Override
    public Optional<Post> handle(UpdatePostCommand command) {
        var post = postRepository.findById(command.postId().value());
        if (post.isEmpty()) {
            return Optional.empty();
        }
        var existingPost = post.get();
        existingPost.updateContent(command.title(), command.content());
        postRepository.save(existingPost);
        return Optional.of(existingPost);
    }
    
    @Override
    public Optional<Post> handle(PublishPostCommand command) {
        var post = postRepository.findById(command.postId().value());
        if (post.isEmpty()) {
            return Optional.empty();
        }
        var existingPost = post.get();
        existingPost.publish();
        postRepository.save(existingPost);
        return Optional.of(existingPost);
    }
    
    @Override
    public Optional<Post> handle(ArchivePostCommand command) {
        var post = postRepository.findById(command.postId().value());
        if (post.isEmpty()) {
            return Optional.empty();
        }
        var existingPost = post.get();
        existingPost.archive();
        postRepository.save(existingPost);
        return Optional.of(existingPost);
    }
    
    @Override
    public void handle(DeletePostCommand command) {
        postRepository.deleteById(command.postId().value());
    }
    
    @Override
    public Optional<Comment> handle(CreateCommentCommand command) {
        var post = postRepository.findById(command.postId().value());
        if (post.isEmpty()) {
            return Optional.empty();
        }
        
        var comment = new Comment(
            new CommentId(0L), // Will be set by JPA
            command.postId(),
            command.authorId(),
            command.content()
        );
        
        commentRepository.save(comment);
        return Optional.of(comment);
    }
    
    @Override
    public Optional<Comment> handle(UpdateCommentCommand command) {
        var comment = commentRepository.findById(command.commentId().value());
        if (comment.isEmpty()) {
            return Optional.empty();
        }
        var existingComment = comment.get();
        existingComment.updateContent(command.content());
        commentRepository.save(existingComment);
        return Optional.of(existingComment);
    }
    
    @Override
    public void handle(DeleteCommentCommand command) {
        commentRepository.deleteById(command.commentId().value());
    }
}
