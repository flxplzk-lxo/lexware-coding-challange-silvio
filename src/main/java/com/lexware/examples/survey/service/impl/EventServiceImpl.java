package com.lexware.examples.survey.service.impl;

import com.lexware.examples.survey.domain.Event;
import com.lexware.examples.survey.domain.NotificationType;
import com.lexware.examples.survey.domain.Option;
import com.lexware.examples.survey.domain.Participation;
import com.lexware.examples.survey.domain.User;
import com.lexware.examples.survey.exception.PermissionDeniedException;
import com.lexware.examples.survey.persistence.EventRepository;
import com.lexware.examples.survey.persistence.ParticipationRepository;
import com.lexware.examples.survey.service.EventService;
import com.lexware.examples.survey.service.NotificationService;
import com.lexware.examples.survey.service.SurveyService;

import java.util.List;
import java.util.stream.Collectors;

import static com.lexware.examples.survey.persistence.specification.EventSpecifications.byUser;
import static com.lexware.examples.survey.persistence.specification.ParticipationSpecifications.bySurvey;


public class EventServiceImpl implements EventService {
    private final SurveyService surveyService;
    private final EventRepository eventRepository;
    private final NotificationService notificationService;
    private final ParticipationRepository participationRepository;

    public EventServiceImpl(final SurveyService surveyService,
                            final EventRepository eventRepository,
                            final NotificationService notificationService,
                            final ParticipationRepository participationRepository) {
        this.surveyService = surveyService;
        this.eventRepository = eventRepository;
        this.notificationService = notificationService;
        this.participationRepository = participationRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Event createEvent(final Event event, final User authenticatedUser) {
        surveyService.closeSurvey(event.getSurvey(), authenticatedUser);
        notificationService.notifyUsersWithNotificationType(NotificationType.EVENT_PLANNED, event.getSurvey());
        event.setParticipants(
                participationRepository.findAll(bySurvey(event.getSurvey()))
                        .stream()
                        .filter(participation -> participation.getOptions()
                                .stream()
                                .map(Option::getDateTime)
                                .collect(Collectors.toSet())
                                .contains(event.getTime()))
                        .map(Participation::getUser)
                        .collect(Collectors.toSet())
        );
        return eventRepository.save(event);
    }

    @Override
    public List<Event> loadAllEventsForAuthenticatedUser(final User authenticatedUser) {
        requireNonNullUser(authenticatedUser);
        return eventRepository.findAll(byUser(authenticatedUser));
    }

    private void requireNonNullUser(final User user) {
        if (user == null) {
            throw new PermissionDeniedException("initiator must be non null");
        }
    }
}
