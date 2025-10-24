package com.acme.blog.post.interfaces.rest;

import com.acme.blog.post.domain.model.queries.*;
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
 * Posts Controller
 * <p>
 *     REST controller for managing blog posts.
 * </p>
 */
@RestController
@RequestMapping(value = "/api/v1/posts", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Posts", description = "Available Post Endpoints")
public class PostsController extends AuthenticatedController {
    
    private final PostCommandService postCommandService;
    private final PostQueryService postQueryService;
    
    /**
     * Constructor
     * @param postCommandService Post command service
     * @param postQueryService Post query service
     */
    public PostsController(PostCommandService postCommandService, PostQueryService postQueryService) {
        this.postCommandService = postCommandService;
        this.postQueryService = postQueryService;
    }
    
    /**
     * Create a new post
     * @param resource Create post resource
     * @param request HTTP request
     * @return Created post resource
     */
    @PostMapping
    @Operation(summary = "Create a new post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Post created successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<ApiResponseResource<PostResource>> createPost(
            @Valid @RequestBody CreatePostResource resource, 
            HttpServletRequest request) {
        var authorId = getUserId(request);
        if (authorId == null) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("User not found"));
        }
        
        var command = CreatePostCommandFromResourceAssembler.toCommandFromResource(resource, authorId);
        var post = postCommandService.handle(command);
        
        if (post.isEmpty()) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("Post creation failed"));
        }
        
        var postResource = PostResourceFromEntityAssembler.toResourceFromEntity(post.get());
        return ResponseEntity.ok(ApiResponseResource.success(postResource, "Post created successfully"));
    }
    
    /**
     * Get all published posts
     * @return List of published posts
     */
    @GetMapping
    @Operation(summary = "Get all published posts")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Posts retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<ApiResponseResource<List<PostResource>>> getAllPublishedPosts() {
        var query = new GetPublishedPostsQuery();
        var posts = postQueryService.handle(query);
        var postResources = posts.stream()
                .map(PostResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(ApiResponseResource.success(postResources, "Posts retrieved successfully"));
    }
    
    /**
     * Get post by ID
     * @param postId Post ID
     * @return Post resource
     */
    @GetMapping("/{postId}")
    @Operation(summary = "Get post by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Post retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Post not found"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<ApiResponseResource<PostResource>> getPostById(@PathVariable Long postId) {
        var query = new GetPostByIdQuery(new com.acme.blog.post.domain.model.valueobjects.PostId(postId));
        var post = postQueryService.handle(query);
        
        if (post.isEmpty()) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("Post not found"));
        }
        
        var postResource = PostResourceFromEntityAssembler.toResourceFromEntity(post.get());
        return ResponseEntity.ok(ApiResponseResource.success(postResource, "Post retrieved successfully"));
    }
    
    /**
     * Update post
     * @param postId Post ID
     * @param resource Update post resource
     * @param request HTTP request
     * @return Updated post resource
     */
    @PutMapping("/{postId}")
    @Operation(summary = "Update post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Post updated successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "404", description = "Post not found")
    })
    public ResponseEntity<ApiResponseResource<PostResource>> updatePost(
            @PathVariable Long postId,
            @Valid @RequestBody UpdatePostResource resource,
            HttpServletRequest request) {
        var authorId = getUserId(request);
        if (authorId == null) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("User not found"));
        }
        
        var command = UpdatePostCommandFromResourceAssembler.toCommandFromResource(resource, postId);
        var post = postCommandService.handle(command);
        
        if (post.isEmpty()) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("Post not found or update failed"));
        }
        
        var postResource = PostResourceFromEntityAssembler.toResourceFromEntity(post.get());
        return ResponseEntity.ok(ApiResponseResource.success(postResource, "Post updated successfully"));
    }
    
    /**
     * Publish post
     * @param postId Post ID
     * @param request HTTP request
     * @return Published post resource
     */
    @PostMapping("/{postId}/publish")
    @Operation(summary = "Publish post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Post published successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "404", description = "Post not found")
    })
    public ResponseEntity<ApiResponseResource<PostResource>> publishPost(
            @PathVariable Long postId,
            HttpServletRequest request) {
        var authorId = getUserId(request);
        if (authorId == null) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("User not found"));
        }
        
        var command = new com.acme.blog.post.domain.model.commands.PublishPostCommand(
                new com.acme.blog.post.domain.model.valueobjects.PostId(postId));
        var post = postCommandService.handle(command);
        
        if (post.isEmpty()) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("Post not found or publish failed"));
        }
        
        var postResource = PostResourceFromEntityAssembler.toResourceFromEntity(post.get());
        return ResponseEntity.ok(ApiResponseResource.success(postResource, "Post published successfully"));
    }
    
    /**
     * Archive post
     * @param postId Post ID
     * @param request HTTP request
     * @return Archived post resource
     */
    @PostMapping("/{postId}/archive")
    @Operation(summary = "Archive post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Post archived successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "404", description = "Post not found")
    })
    public ResponseEntity<ApiResponseResource<PostResource>> archivePost(
            @PathVariable Long postId,
            HttpServletRequest request) {
        var authorId = getUserId(request);
        if (authorId == null) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("User not found"));
        }
        
        var command = new com.acme.blog.post.domain.model.commands.ArchivePostCommand(
                new com.acme.blog.post.domain.model.valueobjects.PostId(postId));
        var post = postCommandService.handle(command);
        
        if (post.isEmpty()) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("Post not found or archive failed"));
        }
        
        var postResource = PostResourceFromEntityAssembler.toResourceFromEntity(post.get());
        return ResponseEntity.ok(ApiResponseResource.success(postResource, "Post archived successfully"));
    }
    
    /**
     * Delete post
     * @param postId Post ID
     * @param request HTTP request
     * @return Success response
     */
    @DeleteMapping("/{postId}")
    @Operation(summary = "Delete post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Post deleted successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "401", description = "Unauthorized"),
            @ApiResponse(responseCode = "404", description = "Post not found")
    })
    public ResponseEntity<ApiResponseResource<Void>> deletePost(
            @PathVariable Long postId,
            HttpServletRequest request) {
        var authorId = getUserId(request);
        if (authorId == null) {
            return ResponseEntity.badRequest().body(ApiResponseResource.failure("User not found"));
        }
        
        var command = new com.acme.blog.post.domain.model.commands.DeletePostCommand(
                new com.acme.blog.post.domain.model.valueobjects.PostId(postId));
        postCommandService.handle(command);
        
        return ResponseEntity.ok(ApiResponseResource.success(null, "Post deleted successfully"));
    }
}
