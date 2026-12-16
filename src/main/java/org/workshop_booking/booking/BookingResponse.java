package org.workshop_booking.booking;

import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.workshop.Workshop;

import java.sql.Timestamp;

public record BookingResponse(Long id, AppUser user, Workshop workshop, Timestamp bookedTime) {
    public static BookingResponse from(Booking booking) {
	return new BookingResponse(
		booking.getId(),
		booking.getAppUser(),
		booking.getWorkshop(),
		booking.getBookedAt()
	);
    }
}
