package org.workshop_booking.booking;

import org.workshop_booking.error.ActionRefusedException;

public class WorkshopAlreadyStartedException extends ActionRefusedException {
    public WorkshopAlreadyStartedException(Long id) {
	super("Booking Deletion", id, "Workshop Already Started");
    }
}
