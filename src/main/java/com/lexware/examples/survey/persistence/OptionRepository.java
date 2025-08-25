package com.lexware.examples.survey.persistence;

import com.lexware.examples.survey.domain.Option;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;

/**
 * Repository for {@link Option}.
 *
 * 
 */
public interface OptionRepository extends CrudRepository<Option, Long>, JpaSpecificationExecutor<Option> {
}
