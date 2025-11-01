package com.lexware.examples.survey.service.impl;

import com.google.common.collect.Lists;
import com.lexware.examples.survey.domain.*;
import com.lexware.examples.survey.persistence.EmailRepository;
import com.lexware.examples.survey.persistence.NotificationRepository;
import com.lexware.examples.survey.persistence.ParticipationRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class NotificationServiceImplTest {

    private NotificationRepository notificationRepository;
    private EmailRepository emailRepository;
    private ParticipationRepository participationRepository;
    private NotificationServiceImpl notificationService;

    @Before
    public void setUp() {
        notificationRepository = mock(NotificationRepository.class);
        emailRepository = mock(EmailRepository.class);
        participationRepository = mock(ParticipationRepository.class);
        notificationService = new NotificationServiceImpl(notificationRepository, emailRepository, participationRepository);
    }

    @Test
    public void getNotificationsForUser() {
        // TODO

    }

    @Test
    public void notifyUsersWithNotificationType() {
        // given
        Survey survey = new Survey();
        survey.setId(1L);
        survey.setTitle("Umfrage 1");

        User user1 = new User();
        user1.setId(10L);
        user1.setUsername("user1@email.com");

        User user2 = new User();
        user2.setId(11L);
        user2.setUsername("user2@email.com");

        Participation p1 = new Participation();
        p1.setUser(user1);

        Participation p2 = new Participation();
        p2.setUser(user2);

        List<Participation> participations = Lists.newArrayList(p1, p2);
        when(participationRepository.findAll(any())).thenReturn(participations);

        // when
        notificationService.notifyUsersWithNotificationType(NotificationType.EVENT_PLANNED, survey);

        // then
        ArgumentCaptor<List<Notification>> notificationCaptor = ArgumentCaptor.forClass(List.class);
        ArgumentCaptor<List<EmailOutbox>> emailCaptor = ArgumentCaptor.forClass(List.class);

        verify(notificationRepository).saveAll(notificationCaptor.capture());
        verify(emailRepository).saveAll(emailCaptor.capture());

        List<Notification> savedNotifications = notificationCaptor.getValue();
        List<EmailOutbox> savedEmails = emailCaptor.getValue();

        assertEquals(2, savedNotifications.size());
        assertEquals(2, savedEmails.size());

        Notification n1 = savedNotifications.get(0);
        assertEquals(survey, n1.getSurvey());
        assertTrue(n1.getUser() == user1 || n1.getUser() == user2);

        EmailOutbox e1 = savedEmails.get(0);
        assertTrue(e1.getRecipientEmail().equals("user1@email.com") || e1.getRecipientEmail().equals("user2@email.com"));
        assertTrue(e1.getSubject().contains("Neue Veranstaltung"));
        assertTrue(e1.getBody().contains("Die Veranstaltung Umfrage 1 wurde geplant."));
    }

    @Test
    public void getNotificationsForUser1() {
        // TODO

    }

    @Test
    public void notifyUsersWithNotificationType1() {
        // TODO

    }

    @Test
    public void deleteAllNotificationsForSurvey() {
        // TODO

    }
}
