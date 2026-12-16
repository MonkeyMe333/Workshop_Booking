package org.workshop_booking.booking;

import org.workshop_booking.error.ResourceNotFoundException;

public class BookingNotFoundException extends ResourceNotFoundException {
    public BookingNotFoundException(long id) {
	super("Booking", id);
    }
}
