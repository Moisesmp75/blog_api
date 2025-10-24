package com.acme.blog.shared.interfaces.rest;

import org.springframework.beans.factory.annotation.Autowired;

import com.acme.blog.iam.application.internal.outboundservices.tokens.TokenService;
import com.acme.blog.iam.interfaces.acl.IamContextFacade;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Base controller providing authentication utilities.
 */
public abstract class AuthenticatedController {
    
    @Autowired
    protected TokenService tokenService;

    @Autowired
    protected IamContextFacade iamContextFacade;

    /**
     * Extracts the raw JWT from the Authorization header.
     */
    protected String extractToken(HttpServletRequest request) {
        var authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) return null;
        return authHeader.substring(7);
    }

    /**
     * Extracts the username from the JWT.
     */
    protected String getUsername(HttpServletRequest request) {
        var token = extractToken(request);
        if (token == null) return null;
        return tokenService.getUsernameFromToken(token);
    }

    /**
     * Extracts the user ID (domain-level ID) from the JWT via ACL.
     */
    protected Long getUserId(HttpServletRequest request) {
        var username = getUsername(request);
        if (username == null) return null;
        return iamContextFacade.fetchUserIdByUsername(username);
    }
}
