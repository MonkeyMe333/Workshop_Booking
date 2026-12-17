package org.workshop_booking.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {
    private final String resource;
    private final Long id;
    public ResourceNotFoundException(String resource, Long id) {
	super(resource + ' ' + id + " does not exist.");
	this.resource = resource;
	this.id = id;
    }

    public String getResource() {
	return resource;
    }

    public Long getId() {
	return id;
    }
}
