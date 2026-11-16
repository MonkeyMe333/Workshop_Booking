package org.workshop_booking.workshop;

public class WorkshopNotFoundException extends RuntimeException {

    private final Long id;

    public WorkshopNotFoundException(long id) {
	super("Workshop " + id + " dose not exist.");
	this.id = id;
    }

    public Long getId() {
	return id;
    }
}
