package org.workshop_booking.booking;

import java.time.LocalDateTime;

public record BookingView(Long id, String workshopTitle, LocalDateTime workshopStartTime,
                          LocalDateTime bookedAt, boolean cancellable) {

    public static BookingView from(Booking booking) {
        LocalDateTime startTime = booking.getWorkshop().getStartTime();
        return new BookingView(
                booking.getId(),
                booking.getWorkshop().getTitle(),
                startTime,
                booking.getBookedAt(),
                LocalDateTime.now().isBefore(startTime)
        );
    }
}
