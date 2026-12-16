package org.workshop_booking.workshop;

import java.sql.Timestamp;

public record WorkshopResponse(Long id, String title, String category, String presenter, int durationMinutes, int capacity, Timestamp startTime) {

    public static WorkshopResponse from(Workshop workshop) {
        return new WorkshopResponse(
                workshop.getId(),
                workshop.getTitle(),
                workshop.getCategory(),
                workshop.getPresenter(),
                workshop.getDurationMinutes(),
                workshop.getCapacity(),
                workshop.getStartTime()
        );
    }
}