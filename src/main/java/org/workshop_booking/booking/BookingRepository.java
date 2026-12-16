package org.workshop_booking.booking;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser_IdOrderById(Long userId);

    List<Booking> userId(Long userId);
}
