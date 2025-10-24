package com.acme.blog.post.application.internal.queryservices;

import com.acme.blog.post.application.internal.outboundservices.ExternalProfileService;
import com.acme.blog.post.domain.model.aggregates.Post;
import com.acme.blog.post.domain.model.entities.Comment;
import com.acme.blog.post.domain.model.queries.*;
import com.acme.blog.post.domain.model.valueobjects.PostId;
import com.acme.blog.post.domain.services.PostQueryService;
import com.acme.blog.post.infrastructure.persistence.jpa.repositories.CommentRepository;
import com.acme.blog.post.infrastructure.persistence.jpa.repositories.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Post Query Service Implementation
 * <p>
 * Implementation of PostQueryService for handling post queries.
 * </p>
 */
@Service
public class PostQueryServiceImpl implements PostQueryService {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    private final ExternalProfileService externalProfileService;

    /**
     * Constructor
     * 
     * @param postRepository    Post repository
     * @param commentRepository Comment repository
     */
    public PostQueryServiceImpl(PostRepository postRepository, CommentRepository commentRepository,
            ExternalProfileService externalProfileService) {
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
        this.externalProfileService = externalProfileService;
    }

    @Override
    public List<Post> handle(GetAllPostsQuery query) {
        return postRepository.findAll();
    }

    @Override
    public Optional<Post> handle(GetPostByIdQuery query) {
        var postOpt = postRepository.findById(query.postId().value());
        if (postOpt.isEmpty())
            return Optional.empty();

        var post = postOpt.get();
        var comments = commentRepository.findByPostIdValue(post.getId());

        var commenterIds = comments.stream()
                .map(c -> c.getAuthorId().value())
                .distinct()
                .toList();

        var nameMap = externalProfileService.fetchAuthorFullNamesByUserIds(commenterIds);

        comments.forEach(c -> c.setAuthorFullName(nameMap.getOrDefault(c.getAuthorId().value(), "Unknown Author")));

        post.setComments(comments);
        return Optional.of(post);
    }

    @Override
    public List<Post> handle(GetPostsByAuthorQuery query) {
        return postRepository.findByAuthorIdValue(query.authorId().value());
    }

    @Override
    public List<Post> handle(GetPublishedPostsQuery query) {
        var post = postRepository.findByStatus(com.acme.blog.post.domain.model.valueobjects.PostStatus.PUBLISHED);
        if (post.isEmpty())
            return post;
        
        post.forEach(p -> {
            var comments = this.handle(new GetCommentsByPostQuery(new PostId(p.getId())));
            if (!comments.isEmpty()) {
                p.getComments().clear();
                p.getComments().addAll(comments);
            }
        });

        return post;
    }

    @Override
    public List<Comment> handle(GetCommentsByPostQuery query) {
        var comments = commentRepository.findByPostIdValue(query.postId().value());
        if (comments.isEmpty())
            return comments;

        var authorIds = comments.stream()
                .map(c -> c.getAuthorId().value())
                .distinct()
                .toList();

        var authorNameMap = externalProfileService.fetchAuthorFullNamesByUserIds(authorIds);

        comments.forEach(comment -> comment.setAuthorFullName(
                authorNameMap.getOrDefault(comment.getAuthorId().value(), "Unknown Author")));
        return comments;
    }

    @Override
    public Optional<Comment> handle(GetCommentByIdQuery query) {
        return commentRepository.findById(query.commentId().value());
    }
}
