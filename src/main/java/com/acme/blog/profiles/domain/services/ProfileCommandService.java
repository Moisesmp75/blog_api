package com.acme.blog.profiles.domain.services;
import java.util.Optional;

import com.acme.blog.profiles.domain.model.aggregates.Profile;
import com.acme.blog.profiles.domain.model.commands.CreateProfileCommand;

/**
 * Profile Command Service
 */
public interface ProfileCommandService {
    /**
     * Handle Create Profile Command
     *
     * @param command The {@link CreateProfileCommand} Command
     * @return A {@link Profile} instance if the command is valid, otherwise empty
     * @throws IllegalArgumentException if the email address already exists
     */
    Optional<Profile> handle(CreateProfileCommand command);
}

