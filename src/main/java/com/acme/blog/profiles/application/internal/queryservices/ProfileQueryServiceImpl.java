package com.acme.blog.profiles.application.internal.queryservices;

import org.springframework.stereotype.Service;

import com.acme.blog.profiles.domain.model.aggregates.Profile;
import com.acme.blog.profiles.domain.model.queries.GetAllProfilesQuery;
import com.acme.blog.profiles.domain.model.queries.GetProfileByEmailQuery;
import com.acme.blog.profiles.domain.model.queries.GetProfileByIdQuery;
import com.acme.blog.profiles.domain.services.ProfileQueryService;
import com.acme.blog.profiles.infrastructure.persistence.jpa.repositories.ProfileRepository;

import java.util.List;
import java.util.Optional;

/**
 * Profile Query Service Implementation
 */
@Service
public class ProfileQueryServiceImpl implements ProfileQueryService {
    private final ProfileRepository profileRepository;

    /**
     * Constructor
     *
     * @param profileRepository The {@link ProfileRepository} instance
     */
    public ProfileQueryServiceImpl(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    // inherited javadoc
    @Override
    public Optional<Profile> handle(GetProfileByIdQuery query) {
        return profileRepository.findById(query.profileId());
    }

    // inherited javadoc
    @Override
    public Optional<Profile> handle(GetProfileByEmailQuery query) {
        return profileRepository.findByEmailAddress(query.emailAddress());
    }

    // inherited javadoc
    @Override
    public List<Profile> handle(GetAllProfilesQuery query) {
        return profileRepository.findAll();
    }
}
