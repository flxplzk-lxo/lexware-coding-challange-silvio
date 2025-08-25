package com.lexware.examples.survey.service.impl;

import com.lexware.examples.survey.domain.Event;
import com.lexware.examples.survey.domain.Survey;
import com.lexware.examples.survey.domain.User;
import com.lexware.examples.survey.exception.ResourceNotFoundException;
import com.lexware.examples.survey.persistence.EventRepository;
import com.lexware.examples.survey.persistence.ParticipationRepository;
import com.lexware.examples.survey.service.NotificationService;
import com.lexware.examples.survey.service.SurveyService;
import org.junit.Before;
import org.junit.Test;
import org.springframework.data.jpa.domain.Specification;

import static com.google.common.collect.Lists.newArrayList;
import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class EventServiceImplTest {

    private SurveyService surveyService;
    private EventRepository eventRepository;
    private NotificationService notificationService;
    private ParticipationRepository participationRepository;
    private com.lexware.examples.survey.service.EventService serviceUnderTest;

    @Before
    public void setUp() {
        surveyService = mock(SurveyService.class);
        eventRepository = mock(EventRepository.class);
        notificationService = mock(NotificationService.class);
        participationRepository = mock(ParticipationRepository.class);
        serviceUnderTest = new EventServiceImpl(surveyService, eventRepository, notificationService, participationRepository);


    }

    @Test
    public void createEvent() {
        //GIVEN
        Event event = mock(Event.class);
        User user = mock(User.class);
        Survey survey = mock(Survey.class);

        when(event.getSurvey()).thenReturn(survey);
        when(eventRepository.save(event)).thenReturn(event);


        //WHEN
        Event returned = serviceUnderTest.createEvent(event, user);

        //THEN
        assertEquals(returned, event);
        verify(participationRepository, times(1)).findAll(any(Specification.class));
        verify(surveyService, times(1)).closeSurvey(survey, user);
    }

    @Test(expected = ResourceNotFoundException.class)
    public void createEventNoSurvey() {
        //GIVEN
        Event event = mock(Event.class);
        User user = mock(User.class);
        Survey survey = mock(Survey.class);
        Exception exception = mock(ResourceNotFoundException.class);

        when(event.getSurvey()).thenReturn(survey);
        surveyService.closeSurvey(survey, user);
        doThrow(exception).when(surveyService).closeSurvey(survey, user);
        when(eventRepository.save(event)).thenReturn(event);


        //WHEN
        Event returned = serviceUnderTest.createEvent(event, user);

        //THEN
        fail();
    }
}
