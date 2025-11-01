package com.lexware.examples.survey.service.impl;

import com.lexware.examples.survey.domain.EmailOutbox;
import com.lexware.examples.survey.persistence.EmailRepository;
import com.lexware.examples.survey.persistence.specification.EmailSpecification;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmailServiceImpl {

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(EmailServiceImpl.class);
    private final EmailRepository emailRepository;
    private final JavaMailSender mailSender;

    private static final int MAX_RETRIES = 3;

    public EmailServiceImpl(EmailRepository emailRepository, JavaMailSender mailSender) {
        this.emailRepository = emailRepository;
        this.mailSender = mailSender;
    }

    @Scheduled(fixedDelay = 5000)
    public void fixedScheduler() {
        Specification<EmailOutbox> spec = Specification.where(EmailSpecification.hasStatus("PENDING"));
        List<EmailOutbox> pendingEmails = emailRepository.findAll(spec);

        for (EmailOutbox email : pendingEmails) {
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setTo(email.getRecipientEmail());
                message.setSubject(email.getSubject());
                message.setText(email.getBody());

                mailSender.send(message);

                email.setStatus("SENT");
                email.setSentAt(LocalDateTime.now());
                emailRepository.save(email);

            } catch (Exception e) {
                int retries = email.getRetryCount() + 1;
                email.setRetryCount(retries);

                if (retries >= MAX_RETRIES) {
                    email.setStatus("FAILED");
                    log.error("Email permanently failed after {} retries to {}", retries, email.getRecipientEmail(), e);
                } else {
                    log.warn("Email send failed, will retry {}/{} to {}", retries, MAX_RETRIES, email.getRecipientEmail(), e);
                }
            }
        }
    }
}
