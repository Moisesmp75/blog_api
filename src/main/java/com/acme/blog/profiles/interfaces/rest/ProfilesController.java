package com.acme.blog.profiles.interfaces.rest;

import com.acme.blog.profiles.domain.model.queries.GetAllProfilesQuery;
import com.acme.blog.profiles.domain.model.queries.GetProfileByIdQuery;
import com.acme.blog.profiles.domain.services.ProfileCommandService;
import com.acme.blog.profiles.domain.services.ProfileQueryService;
import com.acme.blog.profiles.interfaces.rest.resources.CreateProfileResource;
import com.acme.blog.profiles.interfaces.rest.resources.ProfileResource;
import com.acme.blog.profiles.interfaces.rest.transform.CreateProfileCommandFromResourceAssembler;
import com.acme.blog.profiles.interfaces.rest.transform.ProfileResourceFromEntityAssembler;
import com.acme.blog.shared.interfaces.rest.AuthenticatedController;
import com.acme.blog.shared.interfaces.rest.resources.ApiResponseResource;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ProfilesController
 */
@RestController
@RequestMapping(value = "/api/v1/profiles", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Profiles", description = "Available Profile Endpoints")
public class ProfilesController extends AuthenticatedController {
    private final ProfileCommandService profileCommandService;
    private final ProfileQueryService profileQueryService;

    /**
     * Constructor
     * @param profileCommandService The {@link ProfileCommandService} instance
     * @param profileQueryService The {@link ProfileQueryService} instance
     */
    public ProfilesController(ProfileCommandService profileCommandService, ProfileQueryService profileQueryService) {
        this.profileCommandService = profileCommandService;
        this.profileQueryService = profileQueryService;
    }

    /**
     * Create a new profile
     * @param resource The {@link CreateProfileResource} instance
     * @return A {@link ProfileResource} resource for the created profile, or a bad request response if the profile could not be created.
     */
    @PostMapping
    @Operation(summary = "Create a new profile")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Profile created"),
            @ApiResponse(responseCode = "400", description = "Bad request")})
    public ResponseEntity<ApiResponseResource<ProfileResource>> createProfile(@RequestBody CreateProfileResource resource, HttpServletRequest request) {
        var userId = getUserId(request);
        if (userId == null) return ResponseEntity.badRequest().body(ApiResponseResource.failure("User not found"));
        var createProfileCommand = CreateProfileCommandFromResourceAssembler.toCommandFromResource(resource, userId);
        var profile = profileCommandService.handle(createProfileCommand);
        if (profile.isEmpty()) return ResponseEntity.badRequest().body(ApiResponseResource.failure("Profile creation failed"));
        var createdProfile = profile.get();
        var profileResource = ProfileResourceFromEntityAssembler.toResourceFromEntity(createdProfile);
        return ResponseEntity.ok(ApiResponseResource.success(profileResource, "Profile created successfully"));
    }

    /**
     * Get a profile by ID
     * @param profileId The profile ID
     * @return A {@link ProfileResource} resource for the profile, or a not found response if the profile could not be found.
     */
    @GetMapping("/{profileId}")
    @Operation(summary = "Get a profile by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Profile found"),
            @ApiResponse(responseCode = "404", description = "Profile not found")})
    public ResponseEntity<ApiResponseResource<ProfileResource>> getProfileById(@PathVariable Long profileId) {
        var getProfileByIdQuery = new GetProfileByIdQuery(profileId);
        var profile = profileQueryService.handle(getProfileByIdQuery);
        if (profile.isEmpty()) return ResponseEntity.badRequest().body(ApiResponseResource.failure("Profile not found"));
        var profileEntity = profile.get();
        var profileResource = ProfileResourceFromEntityAssembler.toResourceFromEntity(profileEntity);
        return ResponseEntity.ok(ApiResponseResource.success(profileResource, "Profile retrieved successfully"));
    }

    /**
     * Get all profiles
     * @return A list of {@link ProfileResource} resources for all profiles, or a not found response if no profiles are found.
     */
    @GetMapping
    @Operation(summary = "Get all profiles")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Profiles found"),
            @ApiResponse(responseCode = "404", description = "Profiles not found")})
    public ResponseEntity<ApiResponseResource<List<ProfileResource>>> getAllProfiles() {
        var profiles = profileQueryService.handle(new GetAllProfilesQuery());
        if (profiles.isEmpty()) return ResponseEntity.badRequest().body(ApiResponseResource.failure("Profiles not found"));
        var profileResources = profiles.stream()
                .map(ProfileResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(ApiResponseResource.success(profileResources, "Profiles retrieved successfully"));
    }

}
