package org.workshop_booking.booking;

import jakarta.validation.constraints.NotNull;
import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.workshop.Workshop;

import java.time.LocalDateTime;

public record BookingRequest(
    @NotNull
    AppUser student,

    @NotNull
    Workshop workshop,

    @NotNull
    LocalDateTime bookedAt
    ) {
}
