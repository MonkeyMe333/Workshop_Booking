package org.workshop_booking.workshop;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.sql.Timestamp;

public record WorkshopRequest(
    @NotBlank(message = "Must not be blank.")
    @Size(max = 100, message = "must not exceed {max} characters.")
    String title,

    @NotBlank(message = "Must not be blank.")
    @Size(max = 40, message = "must not exceed {max} characters.")
    String category,

    @NotBlank(message = "Must not be blank.")
    @Size(max = 100, message = "must not exceed {max} characters.")
    String presenter,

    @NotNull
    @Positive
    int durationMinutes,

    @NotNull
    @Positive
    int capacity,

    @NotNull
    Timestamp startTime
    ) {
}
