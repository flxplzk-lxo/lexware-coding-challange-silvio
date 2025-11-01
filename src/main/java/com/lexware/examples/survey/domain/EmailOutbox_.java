package com.lexware.examples.survey.domain;

import javax.persistence.metamodel.SingularAttribute;

public class EmailOutbox_ extends AuditModel_ {
    public static volatile SingularAttribute<EmailOutbox, String> status;
    public static volatile SingularAttribute<EmailOutbox, String> recipientEmail;
}
