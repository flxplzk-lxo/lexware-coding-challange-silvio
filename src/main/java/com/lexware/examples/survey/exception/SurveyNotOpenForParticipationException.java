package com.lexware.examples.survey.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


@ResponseStatus(value = HttpStatus.FORBIDDEN)
public class SurveyNotOpenForParticipationException extends SurveyApplicationException {
    public SurveyNotOpenForParticipationException(String message) {
        super(message);
    }
}
