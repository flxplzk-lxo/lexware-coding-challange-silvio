package com.lexware.examples.survey.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


@ResponseStatus(HttpStatus.BAD_REQUEST)
public class MissingDataException extends SurveyApplicationException {
    public MissingDataException(String message) {
        super(message);
    }
}
