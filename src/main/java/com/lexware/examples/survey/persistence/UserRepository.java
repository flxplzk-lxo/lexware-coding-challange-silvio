package com.lexware.examples.survey.persistence;

import com.lexware.examples.survey.domain.User;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;

/**
 * Repository for {@link User}.
 *
 * 
 */
public interface UserRepository extends CrudRepository<User, Long>, JpaSpecificationExecutor<User> {
}
