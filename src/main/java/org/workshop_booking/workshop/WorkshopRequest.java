package org.workshop_booking.workshop;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public record WorkshopRequest(
        @NotBlank(message = "Title is required.")
@Size(max = 100, message = "Title must be at most 100 characters.")
String title,

@NotBlank(message = "Category is required.")
@Size(max = 40, message = "Category must be at most 40 characters.")
 String category,

@NotBlank(message = "Presenter is required.")
@Size(max = 100, message = "Presenter must be at most 100 characters.")
 String presenter,

@NotNull(message = "Duration is required.")
@Min(value = 15, message = "Duration must be at least 15 minutes.")
@Max(value = 480, message = "Duration must be at most 480 minutes.")
 Integer durationMinutes,

@NotNull(message = "Capacity is required.")
@Min(value = 1, message = "Capacity must be at least 1.")
@Max(value = 500, message = "Capacity must be at most 500.")
 Integer capacity,

@NotNull(message = "Start time is required.")
@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
        LocalDateTime startTime
) {
}