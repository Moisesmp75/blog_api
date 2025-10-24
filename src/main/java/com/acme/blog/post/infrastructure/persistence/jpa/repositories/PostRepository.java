package com.acme.blog.post.infrastructure.persistence.jpa.repositories;

import com.acme.blog.post.domain.model.aggregates.Post;
import com.acme.blog.post.domain.model.valueobjects.PostStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Post Repository
 * <p>
 *     Repository for managing Post entities.
 * </p>
 */
@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    
    /**
     * Find posts by author ID
     * @param authorId Author ID
     * @return List of posts by author
     */
    List<Post> findByAuthorIdValue(Long authorId);
    
    /**
     * Find posts by status
     * @param status Post status
     * @return List of posts with the given status
     */
    List<Post> findByStatus(PostStatus status);
    
    /**
     * Find published posts by author ID
     * @param authorId Author ID
     * @return List of published posts by author
     */
    List<Post> findByAuthorIdValueAndStatus(Long authorId, PostStatus status);
}
