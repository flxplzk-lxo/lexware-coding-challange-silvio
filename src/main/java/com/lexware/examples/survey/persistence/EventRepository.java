package com.lexware.examples.survey.persistence;

import com.lexware.examples.survey.domain.Event;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;

/**
 * Repository for {@link Event}.
 *
 * 
 */
public interface EventRepository extends CrudRepository<Event, Long>, JpaSpecificationExecutor<Event> {
}
