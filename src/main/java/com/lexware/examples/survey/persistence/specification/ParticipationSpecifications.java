package com.lexware.examples.survey.persistence.specification;

import com.lexware.examples.survey.domain.Participation;
import com.lexware.examples.survey.domain.Participation_;
import com.lexware.examples.survey.domain.Survey;
import com.lexware.examples.survey.domain.User;
import org.springframework.data.jpa.domain.Specification;

/**
 * Specifications for {@link Participation}.
 *
 * 
 */
public class ParticipationSpecifications {
    public static Specification<Participation> withSurvey(final Survey survey) {
        return (Specification<Participation>) (root, criteriaQuery, criteriaBuilder) ->
                criteriaBuilder.equal(root.get(Participation_.survey), survey);
    }

    public static Specification<Participation> withSurveyAndUser(final Survey survey, final User user) {
        return (Specification<Participation>) (root, criteriaQuery, criteriaBuilder) ->
                criteriaBuilder.and(
                        criteriaBuilder.equal(root.get(Participation_.survey), survey),
                        criteriaBuilder.equal(root.get(Participation_.user), user)
                );
    }

    public static Specification<Participation> bySurvey(final Survey survey) {
        return (Specification<Participation>) (root, query, criteriaBuilder) -> survey == null
                ? criteriaBuilder.isNull(root.get(Participation_.survey))
                : criteriaBuilder.equal(root.get(Participation_.survey), survey);
    }

}
