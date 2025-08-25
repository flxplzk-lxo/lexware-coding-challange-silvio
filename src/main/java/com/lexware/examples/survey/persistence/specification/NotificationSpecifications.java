package com.lexware.examples.survey.persistence.specification;

import com.lexware.examples.survey.domain.Notification;
import com.lexware.examples.survey.domain.Notification_;
import com.lexware.examples.survey.domain.Survey;
import com.lexware.examples.survey.domain.User;
import org.springframework.data.jpa.domain.Specification;

/**
 * Specifications for {@link Notification}.
 *
 * 
 */
public class NotificationSpecifications {
    public static Specification<Notification> byUser(User authenticatedUser) {
        return (Specification<Notification>) (root, query, criteriaBuilder) -> authenticatedUser == null
                ? criteriaBuilder.isNull(root.get(Notification_.user))
                : criteriaBuilder.equal(root.get(Notification_.user), authenticatedUser);
    }

    public static Specification<Notification> bySurvey(final Survey survey) {
        return (Specification<Notification>) (root, query, criteriaBuilder) -> survey == null
                ? criteriaBuilder.isNull(root.get(Notification_.survey))
                : criteriaBuilder.equal(root.get(Notification_.survey), survey);
    }
}
