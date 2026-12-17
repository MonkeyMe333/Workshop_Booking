package org.workshop_booking.workshop;

import java.time.LocalDateTime;

public record WorkshopView(Long id, String title, String category, String presenter, int durationMinutes,
                           int capacity, LocalDateTime startTime, long bookingCount, long seatsLeft,
                           boolean full, boolean started, boolean alreadyBooked) {

    public static WorkshopView from(Workshop workshop, long bookingCount, boolean alreadyBooked) {
        LocalDateTime startTime = workshop.getStartTime();
        long seatsLeft = Math.max(0, workshop.getCapacity() - bookingCount);
        return new WorkshopView(
                workshop.getId(),
                workshop.getTitle(),
                workshop.getCategory(),
                workshop.getPresenter(),
                workshop.getDurationMinutes(),
                workshop.getCapacity(),
                startTime,
                bookingCount,
                seatsLeft,
                seatsLeft == 0,
                !LocalDateTime.now().isBefore(startTime),
                alreadyBooked
        );
    }
}
