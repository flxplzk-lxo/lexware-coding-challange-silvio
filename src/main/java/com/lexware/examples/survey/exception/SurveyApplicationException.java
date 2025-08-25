package com.lexware.examples.survey.exception;

/**
 * ParentException for this application all {@link RuntimeException}'s will be thrown as type of this Exception
 *
 * 
 */
abstract class SurveyApplicationException extends RuntimeException {
    SurveyApplicationException() {
    }

    SurveyApplicationException(String message) {
        super(message);
    }
}
