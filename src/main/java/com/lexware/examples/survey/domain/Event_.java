package com.lexware.examples.survey.domain;

import javax.persistence.metamodel.SetAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

/**
 * {@link StaticMetamodel} for type {@link Event}
 *
 * 
 */
@StaticMetamodel(Event.class)
public class Event_ extends AuditModel_ {
    public static volatile SingularAttribute<Event, String> title;
    public static volatile SingularAttribute<Event, Survey> survey;
    public static volatile SetAttribute<Event, User> participants;
}
