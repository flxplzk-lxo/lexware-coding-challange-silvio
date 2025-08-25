package com.lexware.examples.survey.persistence.specification;

import com.lexware.examples.survey.domain.Option;
import com.lexware.examples.survey.domain.Option_;
import com.lexware.examples.survey.domain.Survey;
import org.springframework.data.jpa.domain.Specification;

import java.util.Date;

/**
 * Specifications for {@link Option}.
 *
 * 
 */
public class OptionSpecifications {
    public static Specification<Option> hasSurvey(final Survey survey) {
        return (Specification<Option>) (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get(Option_.survey), survey);
    }

    public static Specification<Option> hasDateTime(final Date dateTime) {
        return (Specification<Option>) (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get(Option_.dateTime), dateTime);
    }
}
