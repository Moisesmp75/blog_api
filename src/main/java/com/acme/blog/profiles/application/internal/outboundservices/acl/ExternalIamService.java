package com.acme.blog.profiles.application.internal.outboundservices.acl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.acme.blog.iam.interfaces.acl.IamContextFacade;
import com.acme.blog.profiles.domain.model.valueobjects.UserId;

/**
 * External Iam Service
 */
@Service
public class ExternalIamService {
    private final IamContextFacade iamContextFacade;

    /**
     * Constructor
     *
     * @param IamContextFacade Iam Context Facade
     */
    public ExternalIamService(IamContextFacade iamContextFacade)  {
        this.iamContextFacade = iamContextFacade;
    }

    public Optional<UserId> fetchUserIdByUserName(String username) {
        var userId = iamContextFacade.fetchUserIdByUsername(username);
        return userId == 0L ? Optional.empty() : Optional.of(new UserId(userId));
    }
}
