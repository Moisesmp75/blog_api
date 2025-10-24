package com.acme.blog.iam.interfaces.rest;

import com.acme.blog.iam.domain.services.UserCommandService;
import com.acme.blog.iam.interfaces.rest.resources.AuthenticatedUserResource;
import com.acme.blog.iam.interfaces.rest.resources.SignInResource;
import com.acme.blog.iam.interfaces.rest.resources.SignUpResource;
import com.acme.blog.iam.interfaces.rest.resources.UserResource;
import com.acme.blog.iam.interfaces.rest.transform.AuthenticatedUserResourceFromEntityAssembler;
import com.acme.blog.iam.interfaces.rest.transform.SignInCommandFromResourceAssembler;
import com.acme.blog.iam.interfaces.rest.transform.SignUpCommandFromResourceAssembler;
import com.acme.blog.iam.interfaces.rest.transform.UserResourceFromEntityAssembler;
import com.acme.blog.shared.interfaces.rest.resources.ApiResponseResource;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
// import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/authentication", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Authentication", description = "Available Authentication Endpoints")
public class AuthenticationController {
    private final UserCommandService userCommandService;

    public AuthenticationController(UserCommandService userCommandService) {
        this.userCommandService = userCommandService;
    }

    @PostMapping("/sign-up")
    @Operation(summary = "Sign up a new user", description = "Sign up a new user with the provided username, password, and roles.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "User created successfully."),
            @ApiResponse(responseCode = "400", description = "Bad request.")
    })
    public ResponseEntity<ApiResponseResource<UserResource>> signUp(@RequestBody SignUpResource resource) {
        var signUpCommand = SignUpCommandFromResourceAssembler.toCommandFromResource(resource);
        var user = userCommandService.handle(signUpCommand);
        if (user.isEmpty()) return ResponseEntity.badRequest().body(ApiResponseResource.failure("User creation failed"));
        var userEntity = user.get();
        var userResource = UserResourceFromEntityAssembler.toResourceFromEntity(userEntity);
        return ResponseEntity.ok(ApiResponseResource.success(userResource, "User created successfully"));
    }

    @PostMapping("/sign-in")
    @Operation(summary = "Sign in a user", description = "Sign in a user with the provided username and password.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User signed in successfully."),
            @ApiResponse(responseCode = "404", description = "User not found.")
    })
    public ResponseEntity<ApiResponseResource<AuthenticatedUserResource>> signIn(@RequestBody SignInResource resource) {
        var signInCommand = SignInCommandFromResourceAssembler.toCommandFromResource(resource);
        var authenticatedUserResult = userCommandService.handle(signInCommand);
        if (authenticatedUserResult.isEmpty()) return ResponseEntity.badRequest().body(ApiResponseResource.failure("User sign in failed"));
        var authenticatedUser = authenticatedUserResult.get();
        var authenticatedUserResource = AuthenticatedUserResourceFromEntityAssembler.toResourceFromEntity(authenticatedUser.left, authenticatedUser.right);
        return ResponseEntity.ok(ApiResponseResource.success(authenticatedUserResource, "User signed in successfully"));
    }
}
