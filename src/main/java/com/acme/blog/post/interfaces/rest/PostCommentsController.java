package com.acme.blog.post.interfaces.rest;

import com.acme.blog.post.domain.model.queries.GetCommentsByPostQuery;
import com.acme.blog.post.domain.model.queries.GetCommentByIdQuery;
import com.acme.blog.post.domain.services.PostCommandService;
import com.acme.blog.post.domain.services.PostQueryService;
import com.acme.blog.post.interfaces.rest.resources.*;
import com.acme.blog.post.interfaces.rest.transform.*;
import com.acme.blog.shared.interfaces.rest.AuthenticatedController;
import com.acme.blog.shared.interfaces.rest.resources.ApiResponseResource;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Post Comments Controller
 * <p>
 *     REST controller for managing comments on posts.
 * </p>
 */
@RestController
@RequestMapping(value = "/api/v1/posts/{postId}/comments", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Post Comments", description = "Available Post Comment Endpoints")
public class PostCommentsController extends AuthenticatedController {
    
    private final PostCommandService postCommandService;
    private final PostQueryService postQueryService;
    
    /**
     * Constructor
     * @param postCommandService Post command service
     * @param postQueryService Post query service
     */
    public PostCommentsController(PostCommandService postCommandService, PostQueryService postQueryService) {
        this.postCommandService = postCommandService;
        this.postQueryService = postQueryService;
    }
    
    /**
     * Create a new comment on a post
     * @param postId Post ID
     * @param resource Create comment resource
     * @param request HTTP request
     * @return Created comment resource
     */
    @PostMapping
    @Operation(summary = "Create a new comment on a post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Comment created successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<ApiResponseResource<CommentResource>> createComment(
            @PathVariable Long postId,
            @Valid @RequestBody CreateCommentResource resource,
            HttpServletRequest request) {
        var authorId = getUserId(request);
        if (authorId == null) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("User not found"));
        }
        
        var command = CreateCommentCommandFromResourceAssembler.toCommandFromResource(resource, postId, authorId);
        var comment = postCommandService.handle(command);
        
        if (comment.isEmpty()) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("Comment creation failed"));
        }
        
        var commentResource = CommentResourceFromEntityAssembler.toResourceFromEntity(comment.get());
        return ResponseEntity.ok(ApiResponseResource.success(commentResource, "Comment created successfully"));
    }
    
    /**
     * Get all comments for a post
     * @param postId Post ID
     * @return List of comments
     */
    @GetMapping
    @Operation(summary = "Get all comments for a post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comments retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<ApiResponseResource<List<CommentResource>>> getCommentsByPost(@PathVariable Long postId) {
        var query = new GetCommentsByPostQuery(new com.acme.blog.post.domain.model.valueobjects.PostId(postId));
        var comments = postQueryService.handle(query);
        var commentResources = comments.stream()
                .map(CommentResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(ApiResponseResource.success(commentResources, "Comments retrieved successfully"));
    }
    
    /**
     * Get comment by ID
     * @param postId Post ID
     * @param commentId Comment ID
     * @return Comment resource
     */
    @GetMapping("/{commentId}")
    @Operation(summary = "Get comment by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comment retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Comment not found"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<ApiResponseResource<CommentResource>> getCommentById(
            @PathVariable Long postId,
            @PathVariable Long commentId) {
        var query = new GetCommentByIdQuery(new com.acme.blog.post.domain.model.valueobjects.CommentId(commentId));
        var comment = postQueryService.handle(query);
        
        if (comment.isEmpty()) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("Comment not found"));
        }
        
        var commentResource = CommentResourceFromEntityAssembler.toResourceFromEntity(comment.get());
        return ResponseEntity.ok(ApiResponseResource.success(commentResource, "Comment retrieved successfully"));
    }
    
    /**
     * Update comment
     * @param postId Post ID
     * @param commentId Comment ID
     * @param resource Update comment resource
     * @param request HTTP request
     * @return Updated comment resource
     */
    @PutMapping("/{commentId}")
    @Operation(summary = "Update comment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comment updated successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "404", description = "Comment not found")
    })
    public ResponseEntity<ApiResponseResource<CommentResource>> updateComment(
            @PathVariable Long postId,
            @PathVariable Long commentId,
            @Valid @RequestBody UpdateCommentResource resource,
            HttpServletRequest request) {
        var authorId = getUserId(request);
        if (authorId == null) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("User not found"));
        }
        
        var command = UpdateCommentCommandFromResourceAssembler.toCommandFromResource(resource, commentId);
        var comment = postCommandService.handle(command);
        
        if (comment.isEmpty()) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("Comment not found or update failed"));
        }
        
        var commentResource = CommentResourceFromEntityAssembler.toResourceFromEntity(comment.get());
        return ResponseEntity.ok(ApiResponseResource.success(commentResource, "Comment updated successfully"));
    }
    
    /**
     * Delete comment
     * @param postId Post ID
     * @param commentId Comment ID
     * @param request HTTP request
     * @return Success response
     */
    @DeleteMapping("/{commentId}")
    @Operation(summary = "Delete comment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comment deleted successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "404", description = "Comment not found")
    })
    public ResponseEntity<ApiResponseResource<Void>> deleteComment(
            @PathVariable Long postId,
            @PathVariable Long commentId,
            HttpServletRequest request) {
        var authorId = getUserId(request);
        if (authorId == null) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("User not found"));
        }
        
        var command = new com.acme.blog.post.domain.model.commands.DeleteCommentCommand(
                new com.acme.blog.post.domain.model.valueobjects.CommentId(commentId));
        postCommandService.handle(command);
        
        return ResponseEntity.ok(ApiResponseResource.success(null, "Comment deleted successfully"));
    }
}
