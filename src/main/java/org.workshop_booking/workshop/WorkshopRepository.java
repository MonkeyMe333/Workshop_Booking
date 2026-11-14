package org.workshop_booking.workshop;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkshopReopsitory extends JpaRepository<Workshop, Long> {
}
