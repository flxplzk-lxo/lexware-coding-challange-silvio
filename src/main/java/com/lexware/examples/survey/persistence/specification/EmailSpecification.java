package com.lexware.examples.survey.persistence.specification;

import com.lexware.examples.survey.domain.EmailOutbox;
import com.lexware.examples.survey.domain.EmailOutbox_;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

public class EmailSpecification {

    public static Specification<EmailOutbox> hasStatus(String status) {
        return (Root<EmailOutbox> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.equal(root.get(EmailOutbox_.status), status);
    }
}
