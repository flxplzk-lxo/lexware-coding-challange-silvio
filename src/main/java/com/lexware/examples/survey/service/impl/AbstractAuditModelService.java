package com.lexware.examples.survey.service.impl;

import com.lexware.examples.survey.domain.Survey;
import com.lexware.examples.survey.domain.User;
import com.lexware.examples.survey.exception.PermissionDeniedException;
import com.lexware.examples.survey.exception.ResourceNotFoundException;
import com.lexware.examples.survey.persistence.SurveyRepository;

import static com.lexware.examples.survey.persistence.specification.SurveySpecifications.hasIdAndVisibleForUser;


abstract class AbstractAuditModelService {

    protected final SurveyRepository surveyRepository;

    AbstractAuditModelService(final SurveyRepository surveyRepository) {
        this.surveyRepository = surveyRepository;
    }

    void requireNonNullUser(final User initiator) {
        if (initiator == null) {
            throw new PermissionDeniedException("initiator must be non null");
        }
    }

    protected Survey getSurveyVisibleForUser(final Long identifier, final User authenticatedUser) {
        return surveyRepository.findOne(hasIdAndVisibleForUser(identifier, authenticatedUser))
                .orElseThrow(ResourceNotFoundException::new);
    }
}
