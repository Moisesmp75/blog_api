package com.acme.blog.post.infrastructure.persistence.jpa.repositories;

import com.acme.blog.post.domain.model.entities.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Comment Repository
 * <p>
 *     Repository for managing Comment entities.
 * </p>
 */
@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    
    /**
     * Find comments by post ID
     * @param postId Post ID
     * @return List of comments for the post
     */
    List<Comment> findByPostIdValue(Long postId);
    
    /**
     * Find comments by author ID
     * @param authorId Author ID
     * @return List of comments by author
     */
    List<Comment> findByAuthorIdValue(Long authorId);
    
    /**
     * Find comments by post ID and author ID
     * @param postId Post ID
     * @param authorId Author ID
     * @return List of comments for the post by author
     */
    List<Comment> findByPostIdValueAndAuthorIdValue(Long postId, Long authorId);
}
