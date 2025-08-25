package com.lexware.examples.survey.service.impl;

import com.lexware.examples.survey.controller.filtercriterion.FilterCriteria;
import com.lexware.examples.survey.domain.NotificationType;
import com.lexware.examples.survey.domain.Survey;
import com.lexware.examples.survey.domain.SurveyStatus;
import com.lexware.examples.survey.domain.User;
import com.lexware.examples.survey.exception.PermissionDeniedException;
import com.lexware.examples.survey.exception.ResourceNotFoundException;
import com.lexware.examples.survey.exception.SurveyAlreadyExistsException;
import com.lexware.examples.survey.persistence.SurveyRepository;
import com.lexware.examples.survey.service.NotificationService;
import com.lexware.examples.survey.service.OptionService;
import com.lexware.examples.survey.service.ParticipationService;
import com.lexware.examples.survey.service.SurveyService;

import java.util.List;
import java.util.Set;

import static com.lexware.examples.survey.persistence.specification.SurveySpecifications.hasTitle;
import static com.lexware.examples.survey.persistence.specification.SurveySpecifications.isVisibleForUserWithFilterCriteria;

/**
 * UserService implementation.
 *
 * 
 */
public class SurveyServiceImpl extends AbstractAuditModelService implements SurveyService {
    private final NotificationService notificationService;
    private final OptionService optionService;
    private final ParticipationService participationService;

    public SurveyServiceImpl(final SurveyRepository surveyRepository,
                             final NotificationService notificationService,
                             final OptionService optionService,
                             final ParticipationService participationService) {
        super(surveyRepository);
        this.notificationService = notificationService;
        this.optionService = optionService;
        this.participationService = participationService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Survey createSurvey(final Survey survey, final User initiator) {
        requireNonNullUser(initiator);
        requireNonExistent(survey);
        survey.setInitiator(initiator);
        Survey createdSurvey = surveyRepository.save(survey);
        optionService.saveOptionsForSurvey(survey.getOptions(), createdSurvey);
        return createdSurvey;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Survey update(final Survey survey, final User authenticatedUser) {
        final Survey persistedSurvey = findModifiableSurveyWithInitiator(survey, authenticatedUser);
        notificationService.notifyUsersWithNotificationType(NotificationType.SURVEY_CHANGE, survey);
        participationService.deleteAllParticipationsForSurvey(survey);
        optionService.updateOptionsForSurvey(survey);
        // For not getting trouble with JPA, only modifiable field values are copied to the persisted survey
        persistedSurvey.setDescription(survey.getDescription());
        persistedSurvey.setSurveyStatus(survey.getSurveyStatus());
        return surveyRepository.save(persistedSurvey);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void closeSurvey(final Survey surveyToClose, final User authenticatedUser) {
        final Survey persistedSurvey = findModifiableSurveyWithInitiator(surveyToClose, authenticatedUser);
        persistedSurvey.setSurveyStatus(SurveyStatus.CLOSED);
        surveyRepository.save(persistedSurvey);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteSurvey(final Long id, final User authenticatedUser) {
        final Survey existentSurvey = findDeletableSurveyWithInitiator(id, authenticatedUser);
        participationService.deleteAllParticipationsForSurvey(existentSurvey);
        optionService.deleteAllOptionsForSurvey(existentSurvey);
        notificationService.deleteAllNotificationsForSurvey(existentSurvey);
        surveyRepository.delete(existentSurvey);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Survey> loadAllSurveysWithFilterCriteriaAndUser(final Set<FilterCriteria> filterCriteria,
                                                                final User requestingUser) {
        requireNonNullUser(requestingUser);
        return surveyRepository.findAll(isVisibleForUserWithFilterCriteria(requestingUser, filterCriteria));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Survey loadSurveyWithUser(final Long identifier, final User authenticatedUser) {
        requireNonNullUser(authenticatedUser);
        return getSurveyVisibleForUser(identifier, authenticatedUser);
    }

    // ########################################## VALIDATION METHODS ###################################################

    private Survey findDeletableSurveyWithInitiator(Long id, User authenticatedUser) {
        requireNonNullUser(authenticatedUser);
        Survey existentSurvey = surveyRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
        requireInitiator(authenticatedUser, existentSurvey);
        return existentSurvey;
    }

    private Survey findModifiableSurveyWithInitiator(Survey survey, User authenticatedUser) {
        requireNonNullUser(authenticatedUser);
        final Survey persistedSurvey = getExistent(survey);
        requireInitiator(authenticatedUser, persistedSurvey);
        requireValidStatus(persistedSurvey.getSurveyStatus());
        if (isSurveyClose(survey, persistedSurvey)) {
            throw new PermissionDeniedException("Manual closing of survey prohibited. You must create an event for this Survey");
        }
        return persistedSurvey;
    }

    private boolean isSurveyClose(Survey survey, Survey persistedSurvey) {
        return SurveyStatus.CLOSED.equals(survey.getSurveyStatus())
                && !SurveyStatus.CLOSED.equals(persistedSurvey.getSurveyStatus());
    }

    private void requireValidStatus(SurveyStatus persistedState) {
        if (SurveyStatus.CLOSED.equals(persistedState)) {
            throw new PermissionDeniedException("Surveys with status CLOSED may not be modified. Surveys must be closed us");
        }
    }

    private Survey getExistent(Survey survey) {
        return surveyRepository.findById(survey.getId())
                .orElseThrow(ResourceNotFoundException::new);
    }

    private void requireNonExistent(final Survey survey) {
        // if survey with title already exists; throw exception
        if (surveyRepository.findOne(hasTitle(survey.getTitle())).isPresent()) {
            throw new SurveyAlreadyExistsException();
        }
    }

    private void requireInitiator(final User requestingUser, final Survey survey) {
        if (!survey.getInitiator().equals(requestingUser)) {
            throw new PermissionDeniedException("User must be initiator of the survey");
        }
    }
}

