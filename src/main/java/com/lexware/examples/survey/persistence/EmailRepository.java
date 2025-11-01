package com.lexware.examples.survey.persistence;

import com.lexware.examples.survey.domain.EmailOutbox;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;

public interface EmailRepository extends CrudRepository<EmailOutbox, Long>, JpaSpecificationExecutor<EmailOutbox> {
}
