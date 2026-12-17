package org.workshop_booking.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice(annotations = RestController.class)
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleNotFound(ResourceNotFoundException exception) {
	ProblemDetail problem =
		ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
	problem.setTitle(exception.getResource() + " not found");
	problem.setProperty("resource", exception.getResource());
	problem.setProperty("id", exception.getId());
	return problem;
    }

    @ExceptionHandler(FieldRuleException.class)
    public ProblemDetail handleFieldRule(FieldRuleException exception) {
	ProblemDetail problem =
		ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
	problem.setProperty("field", exception.getField());
	return problem;
    }

    @ExceptionHandler(ActionRefusedException.class)
    public ProblemDetail handleRefused(ActionRefusedException exception) {
	return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, exception.getMessage());
    }
}
