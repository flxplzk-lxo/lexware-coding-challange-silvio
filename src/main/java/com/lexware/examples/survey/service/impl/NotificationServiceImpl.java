package com.lexware.examples.survey.service.impl;

import com.google.common.collect.Lists;
import com.lexware.examples.survey.domain.*;
import com.lexware.examples.survey.exception.PermissionDeniedException;
import com.lexware.examples.survey.exception.ResourceNotFoundException;
import com.lexware.examples.survey.persistence.EmailRepository;
import com.lexware.examples.survey.persistence.NotificationRepository;
import com.lexware.examples.survey.persistence.ParticipationRepository;
import com.lexware.examples.survey.persistence.specification.NotificationSpecifications;
import com.lexware.examples.survey.service.NotificationService;

import java.util.List;

import static com.lexware.examples.survey.persistence.specification.NotificationSpecifications.byUser;
import static com.lexware.examples.survey.persistence.specification.ParticipationSpecifications.bySurvey;


public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;
    private final ParticipationRepository participationRepository;
    private final EmailRepository emailRepository;

    public NotificationServiceImpl(final NotificationRepository notificationRepository,
                                   final EmailRepository emailRepository,
                                   final ParticipationRepository participationRepository) {
        this.notificationRepository = notificationRepository;
        this.participationRepository = participationRepository;
        this.emailRepository = emailRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Notification> getNotificationsForUser(User authenticatedUser) {
        return Lists.newArrayList(notificationRepository
                .findAll(byUser(authenticatedUser)));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void notifyUsersWithNotificationType(final NotificationType type,
                                                final Survey targetSurvey) {
        final List<Participation> participationsOfSurvey = participationRepository.findAll(bySurvey(targetSurvey));
        final List<Notification> notifications = Lists.newArrayList();
        final List<EmailOutbox> emails = Lists.newArrayList();
        participationsOfSurvey.forEach(participation -> {
                    notifications.add(new Notification(participation.getUser(), targetSurvey, type));

                    if (type == NotificationType.EVENT_PLANNED) {
                        emails.add(new EmailOutbox(
                                targetSurvey.getId(),
                                participation.getUser().getUsername(),
                                "Neue Veranstaltung verfügbar",
                                String.format("Die Veranstaltung %s wurde geplant.", targetSurvey.getTitle())
                        ));
                    }

                }
        );
        emailRepository.saveAll(emails);
        notificationRepository.saveAll(notifications);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteAllNotificationsForSurvey(final Survey survey) {
        final List<Notification> notifications = notificationRepository
                .findAll(NotificationSpecifications.bySurvey(survey));
        notificationRepository.deleteAll(notifications);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteNotificationWithUser(final Long notificationId, final User user) {
        final Notification existentNotification = notificationRepository.findById(notificationId)
                .orElseThrow(ResourceNotFoundException::new);
        if (user == null || !user.equals(existentNotification.getUser())) {
            throw new PermissionDeniedException("User must be non null or affected user.");
        }
        notificationRepository.deleteById(notificationId);
    }
}
