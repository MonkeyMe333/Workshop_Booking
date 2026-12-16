package org.workshop_booking.workshop;

import org.workshop_booking.error.ResourceNotFoundException;

public class WorkshopNotFoundException extends ResourceNotFoundException {
    public WorkshopNotFoundException(long id) {
	super("Workshop", id);
    }
}
