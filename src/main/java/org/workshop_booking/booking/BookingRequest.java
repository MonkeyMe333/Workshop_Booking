package org.workshop_booking.booking;

import jakarta.validation.constraints.NotNull;
import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.workshop.Workshop;

import java.sql.Timestamp;

public record BookingRequest(
    @NotNull
    AppUser user,

    @NotNull
    Workshop workshop,

    @NotNull
    Timestamp bookedTime
    ) {
}