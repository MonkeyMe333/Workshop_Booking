package org.workshop_booking.booking;

import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.workshop.Workshop;

import java.time.LocalDateTime;

public record BookingResponse(Long id, AppUser student, Workshop workshop, LocalDateTime bookedAt) {
    public static BookingResponse from(Booking booking) {
	return new BookingResponse(
		booking.getId(),
		booking.getStudent(),
		booking.getWorkshop(),
		booking.getBookedAt()
	);
    }
}
