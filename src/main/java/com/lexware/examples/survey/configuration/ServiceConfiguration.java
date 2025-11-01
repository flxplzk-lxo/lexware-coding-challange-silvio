package com.lexware.examples.survey.configuration;

import com.lexware.examples.survey.persistence.*;
import com.lexware.examples.survey.service.AuthenticationService;
import com.lexware.examples.survey.service.EventService;
import com.lexware.examples.survey.service.NotificationService;
import com.lexware.examples.survey.service.OptionService;
import com.lexware.examples.survey.service.ParticipationService;
import com.lexware.examples.survey.service.SurveyService;
import com.lexware.examples.survey.service.UserService;
import com.lexware.examples.survey.service.impl.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Bean Service Configuration
 *
 * 
 */
@Configuration
public class ServiceConfiguration {

    @Bean
    @Scope(value = "singleton")
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    @Scope(value = "singleton")
    public UserService userService(final UserRepository userRepository,
                                   final PasswordEncoder passwordEncoder) {
        return new UserServiceImpl(userRepository, passwordEncoder);
    }

    @Bean
    @Scope(value = "singleton")
    public SurveyService surveyService(final SurveyRepository surveyRepository,
                                       final NotificationService notificationService,
                                       final OptionService optionService,
                                       final ParticipationService participationService) {
        return new SurveyServiceImpl(surveyRepository, notificationService, optionService, participationService);
    }

    @Bean
    @Scope(value = "singleton")
    public AuthenticationService authenticationService(final UserService userService) {
        return new AuthenticationServiceImpl(userService);
    }

    @Bean
    @Scope(value = "singleton")
    public NotificationService notificationService(final NotificationRepository notificationRepository,
                                                   final EmailRepository emailRepository,
                                                   final ParticipationRepository participationRespository) {
        return new NotificationServiceImpl(notificationRepository, emailRepository, participationRespository);
    }

    @Bean
    @Scope(value = "singleton")
    public OptionService optionService(final OptionRepository optionRepository,
                                       final SurveyRepository surveyRepository) {
        return new OptionServiceImpl(surveyRepository, optionRepository);
    }

    @Bean
    @Scope(value = "singleton")
    public ParticipationService participationService(final ParticipationRepository participationRepository,
                                                     final SurveyRepository surveyRepository) {
        return new ParticipationServiceImpl(surveyRepository, participationRepository);
    }

    @Bean
    @Scope(value = "singleton")
    public EmailServiceImpl emailService(final EmailRepository emailRepository, final JavaMailSender mailSender)  {
        return new EmailServiceImpl(emailRepository, mailSender);
    }

    @Bean
    @Scope(value = "singleton")
    public EventService eventService(final SurveyService surveyService,
                                     final EventRepository eventRespository,
                                     final NotificationService notificationService,
                                     final ParticipationRepository participationRepository) {
        return new EventServiceImpl(surveyService, eventRespository, notificationService, participationRepository);
    }
}
