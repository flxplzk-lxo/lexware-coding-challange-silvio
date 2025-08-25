package com.lexware.examples.survey.service;

import com.lexware.examples.survey.domain.User;
import com.lexware.examples.survey.exception.UserAlreadyExistsException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.validation.constraints.NotNull;


@Transactional(propagation = Propagation.REQUIRED)
public interface UserService extends UserDetailsService {
    /**
     * Creates new User. username must be unused.
     *
     * @param user to safe
     * @return created user
     * @throws UserAlreadyExistsException if a User with the username already exists
     */
    User createUser(@NotNull final User user);
}
