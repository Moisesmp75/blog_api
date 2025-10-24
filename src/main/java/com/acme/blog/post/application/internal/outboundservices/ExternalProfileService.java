package com.acme.blog.post.application.internal.outboundservices;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.acme.blog.profiles.interfaces.acl.ProfilesContextFacade;

@Service
public class ExternalProfileService {
    private final ProfilesContextFacade profilesContextFacade;

    public ExternalProfileService(ProfilesContextFacade profilesContextFacade) {
        this.profilesContextFacade = profilesContextFacade;
    }

    /**
     * Fetch an author full name by user ID
     * @param userId The user ID
     * @return The author full name
     */
    public Optional<String> fetchAuthorFullNameByUserId(Long userId) {
        var authorFullName = profilesContextFacade.fetchAuthorFullNameByUserId(userId);
        return authorFullName == null ? Optional.empty() : Optional.of(authorFullName);
    }

    public Map<Long, String> fetchAuthorFullNamesByUserIds(List<Long> userIds) {
        Map<Long,String> map = new HashMap<>();
        for (Long id : userIds) {
            fetchAuthorFullNameByUserId(id).ifPresentOrElse(
                name -> map.put(id, name),
                () -> map.put(id, null)
            );
        }
        return map;
    }
}
