package com.lexware.examples.survey.persistence;

import com.lexware.examples.survey.domain.Notification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;

/**
 * Repository for {@link Notification}.
 *
 * 
 */
public interface NotificationRepository extends CrudRepository<Notification, Long>,
        JpaSpecificationExecutor<Notification> {
}
