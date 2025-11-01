package com.lexware.examples.survey.service.impl;

import com.google.common.collect.Lists;
import com.lexware.examples.survey.domain.EmailOutbox;
import com.lexware.examples.survey.persistence.EmailRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class EmailServiceImplTest {

    private EmailRepository emailRepository;
    private JavaMailSender mailSender;
    private EmailServiceImpl emailService;

    @Before
    public void setUp() {
        emailRepository = mock(EmailRepository.class);
        mailSender = mock(JavaMailSender.class);
        emailService = new EmailServiceImpl(emailRepository, mailSender);
    }

    @Test
    public void fixedScheduler_shouldSendPendingEmailsAndMarkAsSent() {
        // given
        EmailOutbox email = new EmailOutbox();
        email.setRecipientEmail("test@example.com");
        email.setSubject("Test");
        email.setBody("Hello");
        email.setStatus("PENDING");
        email.setRetryCount(0);

        List<EmailOutbox> emails = Lists.newArrayList(email);
        when(emailRepository.findAll(any())).thenReturn(emails);

        // when
        emailService.fixedScheduler();

        // then
        ArgumentCaptor<SimpleMailMessage> mailCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender, times(1)).send(mailCaptor.capture());
        verify(emailRepository, times(1)).save(email);

        SimpleMailMessage sentMsg = mailCaptor.getValue();
        assertNotNull(sentMsg.getTo());
        assertEquals("test@example.com", sentMsg.getTo()[0]);
        assertEquals("Test", sentMsg.getSubject());
        assertEquals("Hello", sentMsg.getText());

        assertEquals("SENT", email.getStatus());
        assertNotNull(email.getSentAt());
        assertTrue(email.getSentAt().isBefore(LocalDateTime.now().plusSeconds(1)));
    }

    @Test
    public void fixedScheduler_shouldRetryAndEventuallyFail() {
        // given
        EmailOutbox email = new EmailOutbox();
        email.setRecipientEmail("fail@example.com");
        email.setSubject("Fail");
        email.setBody("Should fail");
        email.setStatus("PENDING");
        email.setRetryCount(2);

        List<EmailOutbox> emails = Lists.newArrayList(email);
        when(emailRepository.findAll(any())).thenReturn(emails);
        doThrow(new RuntimeException("SMTP error")).when(mailSender).send(any(SimpleMailMessage.class));

        // when
        emailService.fixedScheduler();

        // then
        verify(emailRepository, never()).save(email);
        assertEquals(3, email.getRetryCount());
        assertEquals("FAILED", email.getStatus());
    }
}
