package com.lexware.examples.survey.domain;

import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.Test;

public class UserTest {

    @Test
    public void equalsAndHashcode() {
        EqualsVerifier.forClass(User.class)
                .withRedefinedSuperclass()
                .usingGetClass()
                .verify();
    }

}
