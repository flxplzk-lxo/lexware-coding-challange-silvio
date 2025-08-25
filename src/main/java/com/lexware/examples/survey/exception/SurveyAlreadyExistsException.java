package com.lexware.examples.survey.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


@ResponseStatus(value = HttpStatus.CONFLICT)
public class SurveyAlreadyExistsException extends SurveyApplicationException {
    public SurveyAlreadyExistsException() {
        super();
    }
}
