package org.workshop_booking.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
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
}
