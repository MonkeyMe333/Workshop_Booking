package org.workshop_booking.booking;

import java.time.LocalDateTime;

public record RegistrationView(String fullName, String email, LocalDateTime bookedAt) {

    public static RegistrationView from(Booking booking) {
        return new RegistrationView(
                booking.getStudent().getFullName(),
                booking.getStudent().getEmail(),
                booking.getBookedAt()
        );
    }
}
