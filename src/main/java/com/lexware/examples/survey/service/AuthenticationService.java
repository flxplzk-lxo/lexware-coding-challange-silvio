package com.lexware.examples.survey.service;

import com.lexware.examples.survey.domain.User;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Transactional(propagation = Propagation.REQUIRED)
public interface AuthenticationService {

    /**
     * determines the current authenticated {@link User}
     *
     * @return current user if one exists {@code null} otherwise
     */
    User getCurrentAuthenticatedUser();
}
