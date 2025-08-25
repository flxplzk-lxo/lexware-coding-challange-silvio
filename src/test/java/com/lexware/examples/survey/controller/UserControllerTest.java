package com.lexware.examples.survey.controller;

import com.google.common.collect.Lists;
import com.lexware.examples.survey.domain.Notification;
import com.lexware.examples.survey.domain.User;
import com.lexware.examples.survey.service.AuthenticationService;
import com.lexware.examples.survey.service.EventService;
import com.lexware.examples.survey.service.NotificationService;
import com.lexware.examples.survey.service.UserService;
import org.junit.Before;
import org.junit.Test;

import java.security.Principal;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.fail;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class UserControllerTest {
    private UserController controllerUnderTest;
    private UserService userService;
    private AuthenticationService authenticationService;
    private NotificationService notificationService;
    private EventService eventService;

    @Before
    public void setUp() throws Exception {
        userService = mock(UserService.class);
        authenticationService = mock(AuthenticationService.class);
        notificationService = mock(NotificationService.class);
        eventService = mock(EventService.class);
        controllerUnderTest = new UserController(userService, authenticationService, notificationService, eventService);
    }

    @Test
    public void user() {
        // GIVEN
        Principal user = mock(Principal.class);

        // WHEN
        Principal principal = controllerUnderTest.user(user);

        // THEN
        assertThat(principal, is(user));
    }

    @Test
    public void createUser() {
        // GIVEN
        User user = mock(User.class);
        User returnedUser = mock(User.class);

        when(userService.createUser(user)).thenReturn(returnedUser);

        // WHEN
        User createdUser = controllerUnderTest.createUser(user);

        // THEN
        assertThat(createdUser, is(returnedUser));

    }

    @Test(expected = com.lexware.examples.survey.exception.UserAlreadyExistsException.class)
    public void createUserAlreadyExists() {
        // GIVEN
        User user = mock(User.class);
        Exception exception = mock(com.lexware.examples.survey.exception.UserAlreadyExistsException.class);
        User returnedUser = mock(User.class);

        when(userService.createUser(user)).thenThrow(exception);

        // WHEN
        User createdUser = controllerUnderTest.createUser(user);

        // THEN
        fail();

    }

    @Test
    public void getNotifications() {
        // GIVEN
        User user = mock(User.class);
        List<Notification> returnNotifications = Lists.newArrayList(mock(Notification.class), mock(Notification.class));

        when(authenticationService.getCurrentAuthenticatedUser()).thenReturn(user);
        when(notificationService.getNotificationsForUser(user)).thenReturn(returnNotifications);

        // WHEN
        List<Notification> notifications = controllerUnderTest.getNotifications();

        // THEN
        assertThat(notifications, is(returnNotifications));
        verify(authenticationService, times(1)).getCurrentAuthenticatedUser();
    }

    @Test
    public void createEvent() {
        //GIVEN
        User user = mock(User.class);
        com.lexware.examples.survey.domain.Event event = mock(com.lexware.examples.survey.domain.Event.class);

        when(authenticationService.getCurrentAuthenticatedUser()).thenReturn(user);
        when(eventService.createEvent(event, user)).thenReturn(event);

        //WHEN
        com.lexware.examples.survey.domain.Event returned = controllerUnderTest.createEvent(event);

        //THEN
        assertThat(event, is(returned));
        verify(authenticationService, times(1)).getCurrentAuthenticatedUser();
    }

    @Test(expected = com.lexware.examples.survey.exception.PermissionDeniedException.class)
    public void createEventPermissionDenied() {
        //GIVEN
        User user = mock(User.class);
        Exception exception = mock(com.lexware.examples.survey.exception.PermissionDeniedException.class);
        com.lexware.examples.survey.domain.Event event = mock(com.lexware.examples.survey.domain.Event.class);

        when(authenticationService.getCurrentAuthenticatedUser()).thenReturn(user);
        when(eventService.createEvent(event, user)).thenThrow(exception);


        //WHEN
        com.lexware.examples.survey.domain.Event returned = controllerUnderTest.createEvent(event);

        //THEN
        fail();
    }
}
