package com.lexware.examples.survey.service.impl;

import com.lexware.examples.survey.domain.User;
import com.lexware.examples.survey.service.AuthenticationService;
import com.lexware.examples.survey.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


public class AuthenticationServiceImpl implements AuthenticationService {
    private final UserService userService;

    public AuthenticationServiceImpl(UserService userService) {
        this.userService = userService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public User getCurrentAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();
        return authentication == null
                ? null
                : (User) userService.loadUserByUsername(authentication.getName());
    }
}
