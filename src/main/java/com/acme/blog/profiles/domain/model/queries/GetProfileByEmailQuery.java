package com.acme.blog.profiles.domain.model.queries;

import com.acme.blog.profiles.domain.model.valueobjects.EmailAddress;

/**
 * Get Profile By Email Query
 */
public record GetProfileByEmailQuery(EmailAddress emailAddress) {
}

