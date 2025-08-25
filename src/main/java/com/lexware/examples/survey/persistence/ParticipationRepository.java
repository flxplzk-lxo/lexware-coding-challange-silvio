package com.lexware.examples.survey.persistence;

import com.lexware.examples.survey.domain.Participation;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;

/**
 * Repository for {@link Participation}.
 *
 * 
 */
public interface ParticipationRepository extends CrudRepository<Participation, Long>,
        JpaSpecificationExecutor<Participation> {
}
