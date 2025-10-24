package com.acme.blog.post.application.internal.queryservices;

import com.acme.blog.post.domain.model.aggregates.Post;
import com.acme.blog.post.domain.model.entities.Comment;
import com.acme.blog.post.domain.model.queries.*;
import com.acme.blog.post.domain.services.PostQueryService;
import com.acme.blog.post.infrastructure.persistence.jpa.repositories.CommentRepository;
import com.acme.blog.post.infrastructure.persistence.jpa.repositories.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Post Query Service Implementation
 * <p>
 *     Implementation of PostQueryService for handling post queries.
 * </p>
 */
@Service
public class PostQueryServiceImpl implements PostQueryService {
    
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    
    /**
     * Constructor
     * @param postRepository Post repository
     * @param commentRepository Comment repository
     */
    public PostQueryServiceImpl(PostRepository postRepository, CommentRepository commentRepository) {
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
    }
    
    @Override
    public List<Post> handle(GetAllPostsQuery query) {
        return postRepository.findAll();
    }
    
    @Override
    public Optional<Post> handle(GetPostByIdQuery query) {
        return postRepository.findById(query.postId().value());
    }
    
    @Override
    public List<Post> handle(GetPostsByAuthorQuery query) {
        return postRepository.findByAuthorIdValue(query.authorId().value());
    }
    
    @Override
    public List<Post> handle(GetPublishedPostsQuery query) {
        return postRepository.findByStatus(com.acme.blog.post.domain.model.valueobjects.PostStatus.PUBLISHED);
    }
    
    @Override
    public List<Comment> handle(GetCommentsByPostQuery query) {
        return commentRepository.findByPostIdValue(query.postId().value());
    }
    
    @Override
    public Optional<Comment> handle(GetCommentByIdQuery query) {
        return commentRepository.findById(query.commentId().value());
    }
}
