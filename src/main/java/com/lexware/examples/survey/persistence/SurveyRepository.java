package com.lexware.examples.survey.persistence;

import com.lexware.examples.survey.domain.Survey;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;

/**
 * Repository for {@link Survey}.
 *
 * 
 */
public interface SurveyRepository extends CrudRepository<Survey, Long>, JpaSpecificationExecutor<Survey> {
}
