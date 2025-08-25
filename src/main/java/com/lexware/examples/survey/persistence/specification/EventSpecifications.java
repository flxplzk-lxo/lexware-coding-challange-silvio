package com.lexware.examples.survey.persistence.specification;

import com.lexware.examples.survey.domain.Event;
import com.lexware.examples.survey.domain.Event_;
import com.lexware.examples.survey.domain.Survey_;
import com.lexware.examples.survey.domain.User;
import org.springframework.data.jpa.domain.Specification;


public class EventSpecifications {

    @SuppressWarnings("unchecked")
    public static Specification<Event> byUser(final User user) {
        return (Specification<Event>) (root, query, criteriaBuilder) -> criteriaBuilder.or(
                user == null ? criteriaBuilder.isNull(root.get(Event_.survey).get(Survey_.initiator))
                        : criteriaBuilder.equal(root.get(Event_.survey).get(Survey_.initiator), user),
                criteriaBuilder.isMember(user, root.get(Event_.participants)));
    }
}
